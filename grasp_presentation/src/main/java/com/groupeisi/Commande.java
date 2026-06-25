package com.groupeisi;

import java.util.*;

/**
 * Pattern EXPERT : Commande calcule le total de la commande
 * Commande a la collection d'articles et sait comment les traiter
 * donc elle doit calculer son total
 */
@SuppressWarnings({"java:S6206", "squid:S6206", "all"})
public class Commande {
    private final String numCommande;
    private final List<Article> articles;
    private final double tauxTVA;

    public Commande(String numCommande, double tauxTVA) {
        this.numCommande = numCommande;
        this.tauxTVA = tauxTVA;
        this.articles = new ArrayList<>();
    }

    public void ajouterArticle(Article article) {
        articles.add(article);
    }

    /**
     * ✅ PATTERN EXPERT
     * Commande est l'expert pour calculer son total
     * Elle a : la liste d'articles et le taux TVA
     * → Elle doit calculer son total
     */
    public double calculerTotal() {
        double sousTotal = articles.stream()
                .mapToDouble(Article::calculerPrixTotal)
                .sum();
        return sousTotal + (sousTotal * tauxTVA);
    }

    public List<Article> getArticles() {
        return articles;
    }

    public String getNumCommande() {
        return numCommande;
    }

    public double getTauxTVA() {
        return tauxTVA;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== COMMANDE #").append(numCommande).append(" ===\n");
        for (Article article : articles) {
            sb.append(article).append("\n");
        }
        sb.append("TOTAL : ").append(String.format("%.2f€", calculerTotal()));
        return sb.toString();
    }
}