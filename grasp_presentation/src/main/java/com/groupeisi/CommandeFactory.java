package com.groupeisi;

/**
 * Pattern CREATOR : Factory pour créer les Commandes
 * CommandeFactory est responsable de la création contrôlée des commandes
 * Centralise la numérotation et l'initialisation
 */
@SuppressWarnings({"java:S6206", "squid:S6206", "all"})
public class CommandeFactory {
    private static int compteur = 0;
    private static final double TVA_STANDARD = 0.20; // 20% TVA

    private CommandeFactory() {
        // Classe utilitaire, pas d'instanciation
    }

    /**
     * ✅ PATTERN CREATOR
     * CommandeFactory crée les Commandes de manière contrôlée
     * Avantages :
     * - Numérotation centralisée
     * - Initialisation cohérente
     * - Facile à modifier à l'avenir
     */
    public static Commande creerCommande() {
        compteur++;
        return new Commande("CMD-" + compteur, TVA_STANDARD);
    }

    /**
     * Crée une commande avec TVA personnalisée
     */
    public static Commande creerCommande(double tauxTVA) {
        compteur++;
        return new Commande("CMD-" + compteur, tauxTVA);
    }

    /**
     * Retourne le nombre de commandes créées
     */
    public static int getNbCommandesCreees() {
        return compteur;
    }

    /**
     * Réinitialise le compteur (utile pour les tests)
     */
    public static void reinitialiserCompteur() {
        compteur = 0;
    }
}