package entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class Commande {

    private int id;
    private Client client;
    private BigDecimal total;
    private String statut;
    private Date dateCommande;
    private String lieuLivraison;
    private List<CommandeArticle> articles;

    // ✅ Constructeur vide
    public Commande() {}

    // ✅ Constructeur principal
    public Commande(int id, Client client, BigDecimal total,
                    String statut, Date dateCommande, String lieuLivraison) {
        this.id = id;
        this.client = client;
        this.total = total;
        this.statut = statut;
        this.dateCommande = dateCommande;
        this.lieuLivraison = lieuLivraison;
    }

    // ===== GETTERS & SETTERS =====

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Date getDateCommande() { return dateCommande; }
    public void setDateCommande(Date dateCommande) { this.dateCommande = dateCommande; }

    public String getLieuLivraison() { return lieuLivraison; }
    public void setLieuLivraison(String lieuLivraison) { this.lieuLivraison = lieuLivraison; }

    public List<CommandeArticle> getArticles() { return articles; }
    public void setArticles(List<CommandeArticle> articles) { this.articles = articles; }

    // ✅ UTILE POUR LES TABLES
    public int getClientId() {
        return client != null ? client.getId() : 0;
    }
}
