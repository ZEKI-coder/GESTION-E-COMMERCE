package service;

import dao.ArticleDAO;
import dao.Database;
import entity.Article;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.math.BigDecimal;

public class ArticleService {

    private final ArticleDAO articleDAO = new ArticleDAO();

    // 🔎 Vérifier si le stock est suffisant
    public boolean stockDisponible(int articleId, int quantite) {

        String sql = "SELECT stock FROM article WHERE id = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, articleId);
            var rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("stock") >= quantite;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 🔻 Diminuer le stock après commande
    public void diminuerStock(int articleId, int quantite) {

        String sql = "UPDATE article SET stock = stock - ? WHERE id = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, quantite);
            ps.setInt(2, articleId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
