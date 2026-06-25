package com.groupeisi;

import java.util.List;

/**
 * Démonstration complète des patterns GRASP
 * Expert, Creator, Controller
 * Cas d'usage : Système de gestion de commandes pour une pizzeria
 */
@SuppressWarnings({"java:S106", "java:S1192", "java:S1104"})
public class Main {

    private static final String FORMAT_PRIX = "%.2f€";
    private static final String SEPARATEUR = "─".repeat(65);

    public static void main(String[] args) {
        afficherHeader();

        CommandeService service = new CommandeService();

        // =====================================================================
        // PARTIE 1 : PATTERN CREATOR
        // =====================================================================
        System.out.println("  PATTERN CREATOR - Création de commande\n");
        System.out.println("   Client crée une commande via CommandeFactory");

        Client client1 = new Client("Marie Dupont");
        System.out.println("   ✓ Commande créée pour : " + client1.getNom());
        System.out.println("   ✓ Numéro : " + client1.getCommande().getNumCommande());

        // =====================================================================
        // PARTIE 2 : PATTERN EXPERT
        // =====================================================================
        System.out.println("\n  PATTERN EXPERT - Calcul des prix\n");
        System.out.println("   Article est expert pour calculer son prix");
        System.out.println("   Commande est expert pour calculer le total\n");

        System.out.println("   Ajout d'articles :");
        client1.ajouterArticle("Margherita", 12.50, 2, 0.10);
        System.out.println("    Margherita (2x12.50€) avec 10% réduction");

        client1.ajouterArticle("Pepperoni", 14.00, 1, 0.0);
        System.out.println("    Pepperoni (1x14.00€)");

        client1.ajouterArticle("Coca-Cola", 2.50, 3, 0.05);
        System.out.println("    Coca-Cola (3x2.50€) avec 5% réduction\n");

        Commande cmd1 = client1.getCommande();
        System.out.println(cmd1);

        afficherDetailCalcul(cmd1);

        // =====================================================================
        // PARTIE 3 : PATTERN CONTROLLER
        // =====================================================================
        System.out.println("\n  PATTERN CONTROLLER - Traitement des événements\n");
        System.out.println("   Le service traite les événements du système\n");

        System.out.println("    Événement 1 : Validation de commande");
        boolean validee1 = service.validerEtSauvegarderCommande(cmd1);
        if (validee1) {
            System.out.println("    Commande validée avec succès");
        }

        System.out.println("\n    Événement 2 : Traitement du paiement");
        boolean payee1 = service.traiterPaiement(cmd1, 60.00);
        if (payee1) {
            System.out.println("    Paiement effectué avec succès");
        }

        // =====================================================================
        // DEUXIÈME CLIENT
        // =====================================================================
        System.out.println("\n" + SEPARATEUR + "\n");

        Client client2 = new Client("Jean Martin");
        System.out.println("   Nouvelle commande pour : " + client2.getNom());
        System.out.println("   Numéro : " + client2.getCommande().getNumCommande());

        client2.ajouterArticle("Quatre Fromages", 15.00, 1, 0.15);
        client2.ajouterArticle("Eau", 1.50, 2, 0.0);

        Commande cmd2 = client2.getCommande();
        System.out.println("\n   Commande créée :");
        System.out.println(cmd2);

        afficherDetailCalcul(cmd2);

        boolean validee2 = service.validerEtSauvegarderCommande(cmd2);
        if (validee2) {
            System.out.println("    Commande validée avec succès");
        }
        System.out.println();
        boolean payee2 = service.traiterPaiement(cmd2, 20.00);
        if (payee2) {
            System.out.println("    Paiement effectué avec succès");
        }

        // =====================================================================
        // TROISIÈME CLIENT - TVA personnalisée
        // =====================================================================
        System.out.println("\n" + SEPARATEUR + "\n");
        System.out.println("  Commande avec TVA réduite (5.5%) via CommandeFactory");

        Commande cmd3 = CommandeFactory.creerCommande(0.055);
        cmd3.ajouterArticle(new Article("Salade César", 9.00, 2, 0.0));
        cmd3.ajouterArticle(new Article("Jus d'orange", 4.00, 1, 0.0));

        System.out.println("   Numéro : " + cmd3.getNumCommande());
        System.out.println(cmd3);

        afficherDetailCalcul(cmd3);

        boolean validee3 = service.validerEtSauvegarderCommande(cmd3);
        if (validee3) {
            System.out.println("    Commande validée avec succès");
        }
        System.out.println();
        boolean payee3 = service.traiterPaiement(cmd3, 30.00);
        if (payee3) {
            System.out.println("    Paiement effectué avec succès");
        }

        // =====================================================================
        // STATISTIQUES FACTORY
        // =====================================================================
        System.out.println("\n" + SEPARATEUR + "\n");
        System.out.println(" STATISTIQUES CommandeFactory");
        System.out.println("   Nombre total de commandes créées : " + CommandeFactory.getNbCommandesCreees());
        System.out.println("   → 2 avec TVA standard (20%)");
        System.out.println("   → 1 avec TVA réduite (5.5%)");

        // =====================================================================
        // RAPPORT FINAL
        // =====================================================================
        service.afficherRapport();

        // Utilisation des getters du service
        System.out.println("\n Statistiques via les getters du CommandeService :");
        System.out.println("   Commandes dans l'historique : " + service.getNbCommandes());
        System.out.println("   Total des ventes : " + String.format(FORMAT_PRIX, service.getTotalVentes()));
        System.out.println("   Moyenne par commande : " +
                String.format(FORMAT_PRIX, service.getTotalVentes() / service.getNbCommandes()));

        // =====================================================================
        // RÉSUMÉ DES PATTERNS
        // =====================================================================
        afficherResume();

        CommandeFactory.reinitialiserCompteur();
        System.out.println("\n✓ Compteur réinitialisé pour les prochains tests");
    }

    /**
     * Affiche le détail du calcul pour une commande (évite la duplication de code)
     */
    private static void afficherDetailCalcul(Commande cmd) {
        System.out.println("\n   Détail du calcul (EXPERT Pattern) :");
        List<Article> articles = cmd.getArticles();
        for (Article a : articles) {
            double prixAvantReduction = a.getPrixUnitaire() * a.getQuantite();
            double reductionAppliquee = prixAvantReduction * a.getTauxReduction();
            System.out.println("   ├─ " + a.getNom() + " (" + a.getQuantite() + "×" +
                    String.format(FORMAT_PRIX, a.getPrixUnitaire()) + ") - " +
                    (int)(a.getTauxReduction() * 100) + "% = " +
                    String.format(FORMAT_PRIX, prixAvantReduction - reductionAppliquee));
        }
        System.out.println("   ├─ Sous-total = " +
                String.format(FORMAT_PRIX, cmd.calculerTotal() / (1 + cmd.getTauxTVA())));
        System.out.println("   └─ Total avec TVA " + (int)(cmd.getTauxTVA() * 100) + "% = " +
                String.format(FORMAT_PRIX, cmd.calculerTotal()));
    }

    private static void afficherHeader() {
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║          DÉMONSTRATION DES PATTERNS GRASP                      ║");
        System.out.println("║    Expert, Creator, Controller - Système de Pizzeria           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }

    private static void afficherResume() {
        System.out.println("\n\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    RÉSUMÉ DES PATTERNS GRASP                   ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");

        System.out.println(" EXPERT (Information Expert)");
        System.out.println("   Article est l'expert pour calculer son prix total");
        System.out.println("   → Il a : prixUnitaire, quantité, tauxReduction");
        System.out.println("   → Il calcule : sousTotal × (1 - tauxReduction)\n");

        System.out.println("   Commande est l'expert pour calculer son total");
        System.out.println("   → Elle a : collection d'articles, tauxTVA");
        System.out.println("   → Elle calcule : somme(articles) × (1 + TVA)\n");

        System.out.println(" CREATOR (Creator)");
        System.out.println("   CommandeFactory crée les Commandes de manière contrôlée");
        System.out.println("   → Avantage : numérotation centralisée\n");

        System.out.println("   Client crée les Articles qu'il achète");
        System.out.println("   → Avantage : encapsulation, responsabilité claire\n");

        System.out.println(" CONTROLLER (Controller)");
        System.out.println("   CommandeService gère tous les événements système");
        System.out.println("   → Valide les commandes");
        System.out.println("   → Traite les paiements");
        System.out.println("   → Génère les rapports");
        System.out.println("   → Avantage : séparation UI/Métier, testable\n");

        System.out.println("═".repeat(66));
        System.out.println("Conclusion : Chaque classe a UNE responsabilité claire ! ✓");
        System.out.println("═".repeat(66));
    }
}