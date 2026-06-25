package com.groupeisi;

/**
 * Pattern CREATOR : Client crée ses Articles
 * Client est responsable de créer les articles qu'il achète
 */
@SuppressWarnings({"java:S6206", "squid:S6206", "all"})
public class Client {
    private final String nom;
    private final Commande commande;

    public Client(String nom) {
        this.nom = nom;
        // ✅ PATTERN CREATOR : Client utilise CommandeFactory pour créer sa commande
        this.commande = CommandeFactory.creerCommande();
    }

    /**
     * ✅ PATTERN CREATOR
     * Client crée ses articles et les ajoute à sa commande
     * Client est responsable car il "possède" les articles
     */
    public void ajouterArticle(String nom, double prix, int quantite, double reduction) {
        Article article = new Article(nom, prix, quantite, reduction);
        commande.ajouterArticle(article);
    }

    public Commande getCommande() {
        return commande;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public String toString() {
        return "Client{" +
                "nom='" + nom + '\'' +
                ", numCommande='" + commande.getNumCommande() + '\'' +
                ", nbArticles=" + commande.getArticles().size() +
                '}';
    }
}