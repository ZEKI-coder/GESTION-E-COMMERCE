package service;

import dao.*;
import entity.*;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

public class CommandeService {

    private final CommandeDAO commandeDAO = new CommandeDAO();
    private final CommandeArticleDAO commandeArticleDAO = new CommandeArticleDAO();
    private final ArticleService articleService = new ArticleService();

    // 🛒 CRÉER UNE COMMANDE COMPLÈTE
    // Map<Article, Quantité>
    public BigDecimal creerCommande(
            Client client,
            String lieuLivraison,
            Map<Article, Integer> panier
    ) {

        BigDecimal total = BigDecimal.ZERO;

        try (Connection c = Database.getConnection()) {

            c.setAutoCommit(false); // 🔒 TRANSACTION

            // 1️⃣ Créer la commande
            Commande commande = new Commande();
            commande.setClient(client);
            commande.setStatut("EN_ATTENTE");
            commande.setLieuLivraison(lieuLivraison);

            int commandeId = commandeDAO.add(commande);

            if (commandeId <= 0) {
                throw new RuntimeException("Erreur création commande");
            }

            // 2️⃣ Ajouter les articles
            for (Map.Entry<Article, Integer> entry : panier.entrySet()) {

                Article article = entry.getKey();
                int quantite = entry.getValue();

                // 🔴 Vérifier stock
                if (!articleService.stockDisponible(article.getId(), quantite)) {
                    throw new RuntimeException(
                            "Stock insuffisant pour " + article.getNom()
                    );
                }

                BigDecimal prix = article.getPrix();
                BigDecimal sousTotal =
                        prix.multiply(BigDecimal.valueOf(quantite));

                total = total.add(sousTotal);

                commandeArticleDAO.add(
                        commandeId,
                        article.getId(),
                        quantite,
                        prix
                );

                // 🔻 Diminuer stock
                articleService.diminuerStock(article.getId(), quantite);
            }

            // 3️⃣ Mettre à jour le total
            commandeDAO.updateTotal(commandeId, total);

            c.commit(); // ✅
            return total;

        } catch (Exception e) {
            e.printStackTrace();
            try {
                Database.getConnection().rollback(); // ❌
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return BigDecimal.ZERO;
    }

    // 🔄 Changer statut commande (Admin)
    public void changerStatut(int commandeId, String statut) {
        commandeDAO.updateStatut(commandeId, statut);
    }
}
