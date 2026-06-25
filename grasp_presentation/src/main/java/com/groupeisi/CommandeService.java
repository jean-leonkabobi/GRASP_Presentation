package com.groupeisi;

import java.util.*;

/**
 * Pattern CONTROLLER : Service pour gérer les événements
 * <p>
 * CommandeService traite les demandes/événements du système
 * Il NE gère PAS l'affichage (UI) mais seulement la logique métier
 */
@SuppressWarnings({"java:S6206", "squid:S6206", "all"})
public class CommandeService {
    private static final String FORMAT_PRIX = "%.2f€";
    private final List<Commande> historique;

    public CommandeService() {
        this.historique = new ArrayList<>();
    }

    public boolean validerEtSauvegarderCommande(Commande commande) {
        if (commande.getArticles().isEmpty()) {
            System.out.println("❌ Erreur : Commande vide !");
            return false;
        }

        double total = commande.calculerTotal();
        if (total <= 0) {
            System.out.println("❌ Erreur : Total invalide !");
            return false;
        }

        historique.add(commande);
        System.out.println("✓ Commande " + commande.getNumCommande() + " validée et sauvegardée");
        return true;
    }

    public boolean traiterPaiement(Commande commande, double montantPaye) {
        double montantDu = commande.calculerTotal();

        if (montantPaye < montantDu) {
            System.out.println("❌ Montant insuffisant : " + montantPaye + "€ pour " + montantDu + "€");
            return false;
        }

        double monnaie = montantPaye - montantDu;
        System.out.println("✓ Paiement accepté. Monnaie : " + String.format(FORMAT_PRIX, monnaie));
        return true;
    }

    public void afficherRapport() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("RAPPORT DES VENTES");
        System.out.println("=".repeat(50));

        if (historique.isEmpty()) {
            System.out.println("Aucune commande enregistrée");
            return;
        }

        double totalVentes = 0;
        for (Commande cmd : historique) {
            double montant = cmd.calculerTotal();
            System.out.println("Commande " + cmd.getNumCommande() + " : " + String.format(FORMAT_PRIX, montant));
            totalVentes += montant;
        }

        System.out.println("-".repeat(50));
        System.out.println("TOTAL VENTES : " + String.format(FORMAT_PRIX, totalVentes));
        System.out.println("Nombre de commandes : " + historique.size());
        System.out.println("Moyenne par commande : " +
                String.format(FORMAT_PRIX, totalVentes / historique.size()));
    }

    public List<Commande> getHistorique() {
        return new ArrayList<>(historique);
    }

    public int getNbCommandes() {
        return historique.size();
    }

    public double getTotalVentes() {
        return historique.stream()
                .mapToDouble(Commande::calculerTotal)
                .sum();
    }
}