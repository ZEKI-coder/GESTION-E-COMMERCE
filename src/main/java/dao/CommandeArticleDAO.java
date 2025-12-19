package dao;

import entity.Article;
import entity.CommandeArticle;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommandeArticleDAO {

    // =========================
    // ➕ AJOUTER UN ARTICLE À UNE COMMANDE
    // =========================
    public void add(int commandeId,
                    int articleId,
                    int quantite,
                    BigDecimal prixUnitaire) {

        String sql = """
            INSERT INTO commande_article
            (commande_id, article_id, quantite, prix_unitaire)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, commandeId);
            ps.setInt(2, articleId);
            ps.setInt(3, quantite);
            ps.setBigDecimal(4, prixUnitaire);

            ps.executeUpdate();
            System.out.println("✅ Article ajouté à la commande");

        } catch (SQLException e) {
            System.err.println("❌ Erreur ajout article commande");
            e.printStackTrace();
        }
    }
}

// ===============
