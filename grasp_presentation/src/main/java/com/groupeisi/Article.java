package com.groupeisi;

@SuppressWarnings({"java:S6206", "squid:S6206", "all"})

public class Article {
    private final String nom;
    private final double prixUnitaire;
    private final int quantite;
    private final double tauxReduction;

    public Article(String nom, double prixUnitaire, int quantite, double tauxReduction) {
        this.nom = nom;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
        this.tauxReduction = tauxReduction;
    }

    public double calculerPrixTotal() {
        double sousTotal = prixUnitaire * quantite;
        double reduction = sousTotal * tauxReduction;
        return sousTotal - reduction;
    }

    public String getNom() { return nom; }
    public int getQuantite() { return quantite; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public double getTauxReduction() { return tauxReduction; }

    @Override
    public String toString() {
        return String.format("%s (x%d) : %.2f€", nom, quantite, calculerPrixTotal());
    }
}