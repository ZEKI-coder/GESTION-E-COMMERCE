package entity;

import java.math.BigDecimal;

public class CommandeArticle {

    private int id;
    private Commande commande;
    private Article article;
    private int quantite;
    private BigDecimal prixUnitaire;

    public CommandeArticle() {}

    public CommandeArticle(int id, Commande commande,
                           Article article, int quantite,
                           BigDecimal prixUnitaire) {
        this.id = id;
        this.commande = commande;
        this.article = article;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Commande getCommande() { return commande; }
    public void setCommande(Commande commande) { this.commande = commande; }

    public Article getArticle() { return article; }
    public void setArticle(Article article) { this.article = article; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public BigDecimal getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    // 🔢 Total ligne
    public BigDecimal getTotal() {
        return prixUnitaire.multiply(BigDecimal.valueOf(quantite));
    }
}
