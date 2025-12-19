// =========================================
// 1. dao/ArticleDAO.java - VERSION CORRIGÉE
// =========================================
package dao;

import entity.Article;
import entity.Categorie;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticleDAO {

    // ✅ AJOUTER UN ARTICLE
    public void add(Article article) {
        String sql = "INSERT INTO article (nom, description, prix, stock, image_url, categorie_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            // Debug: Afficher les valeurs
            System.out.println("🔍 DEBUG - Ajout article:");
            System.out.println("  Nom: " + article.getNom());
            System.out.println("  Description: " + article.getDescription());
            System.out.println("  Prix: " + article.getPrix());
            System.out.println("  Stock: " + article.getStock());
            System.out.println("  Image: " + article.getImageUrl());
            System.out.println("  Categorie ID: " + (article.getCategorie() != null ? article.getCategorie().getId() : "null"));

            ps.setString(1, article.getNom());
            ps.setString(2, article.getDescription());
            ps.setBigDecimal(3, article.getPrix());
            ps.setInt(4, article.getStock());
            ps.setString(5, article.getImageUrl());

            if (article.getCategorie() != null) {
                ps.setInt(6, article.getCategorie().getId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            int rowsAffected = ps.executeUpdate();
            System.out.println("✅ Lignes affectées: " + rowsAffected);

            // Récupérer l'ID généré
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int generatedId = rs.getInt(1);
                article.setId(generatedId);
                System.out.println("✅ Article créé avec ID: " + generatedId);
            }

        } catch (SQLException e) {
            System.err.println("❌ ERREUR lors de l'ajout de l'article:");
            System.err.println("   Message: " + e.getMessage());
            System.err.println("   SQLState: " + e.getSQLState());
            System.err.println("   ErrorCode: " + e.getErrorCode());
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'ajout de l'article: " + e.getMessage(), e);
        }
    }

    // ✅ RÉCUPÉRER TOUS LES ARTICLES
    public List<Article> getAll() {
        List<Article> articles = new ArrayList<>();

        String sql = "SELECT a.*, c.id as cat_id, c.nom as cat_nom " +
                "FROM article a " +
                "LEFT JOIN categorie c ON a.categorie_id = c.id " +
                "ORDER BY a.id DESC";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("🔍 DEBUG - Récupération des articles...");

            while (rs.next()) {
                Categorie categorie = null;
                if (rs.getInt("cat_id") > 0) {
                    categorie = new Categorie();
                    categorie.setId(rs.getInt("cat_id"));
                    categorie.setNom(rs.getString("cat_nom"));
                }

                Article article = new Article(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getBigDecimal("prix"),
                        rs.getInt("stock"),
                        rs.getString("image_url"),
                        categorie
                );

                articles.add(article);
                System.out.println("  ✅ Article chargé: " + article.getNom());
            }

            System.out.println("✅ Total articles: " + articles.size());

        } catch (SQLException e) {
            System.err.println("❌ ERREUR lors de la récupération des articles:");
            e.printStackTrace();
        }

        return articles;
    }

    // ✅ RÉCUPÉRER PAR ID
    public Article getById(int id) {
        String sql = "SELECT a.*, c.id as cat_id, c.nom as cat_nom " +
                "FROM article a " +
                "LEFT JOIN categorie c ON a.categorie_id = c.id " +
                "WHERE a.id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Categorie categorie = null;
                if (rs.getInt("cat_id") > 0) {
                    categorie = new Categorie();
                    categorie.setId(rs.getInt("cat_id"));
                    categorie.setNom(rs.getString("cat_nom"));
                }

                return new Article(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getBigDecimal("prix"),
                        rs.getInt("stock"),
                        rs.getString("image_url"),
                        categorie
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ✅ METTRE À JOUR UN ARTICLE
    public void update(Article article) {
        String sql = "UPDATE article SET nom = ?, description = ?, prix = ?, " +
                "stock = ?, image_url = ?, categorie_id = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, article.getNom());
            ps.setString(2, article.getDescription());
            ps.setBigDecimal(3, article.getPrix());
            ps.setInt(4, article.getStock());
            ps.setString(5, article.getImageUrl());

            if (article.getCategorie() != null) {
                ps.setInt(6, article.getCategorie().getId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.setInt(7, article.getId());

            int rowsAffected = ps.executeUpdate();
            System.out.println("✅ Article mis à jour. Lignes affectées: " + rowsAffected);

        } catch (SQLException e) {
            System.err.println("❌ ERREUR lors de la mise à jour:");
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la mise à jour: " + e.getMessage(), e);
        }
    }

    // ✅ SUPPRIMER UN ARTICLE
    public void delete(int id) {
        String sql = "DELETE FROM article WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Article supprimé (ID: " + id + ")");
            } else {
                System.out.println("⚠️ Aucun article trouvé avec l'ID: " + id);
            }

        } catch (SQLException e) {
            System.err.println("❌ ERREUR lors de la suppression:");
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la suppression: " + e.getMessage(), e);
        }
    }

    // ✅ RECHERCHER DES ARTICLES
    public List<Article> search(String keyword) {
        List<Article> articles = new ArrayList<>();

        String sql = "SELECT a.*, c.id as cat_id, c.nom as cat_nom " +
                "FROM article a " +
                "LEFT JOIN categorie c ON a.categorie_id = c.id " +
                "WHERE a.nom LIKE ? OR a.description LIKE ? " +
                "ORDER BY a.id DESC";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String searchPattern = "%" + keyword + "%";
            ps.setString(1, searchPattern);
            ps.setString(2, searchPattern);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Categorie categorie = null;
                if (rs.getInt("cat_id") > 0) {
                    categorie = new Categorie();
                    categorie.setId(rs.getInt("cat_id"));
                    categorie.setNom(rs.getString("cat_nom"));
                }

                articles.add(new Article(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("description"),
                        rs.getBigDecimal("prix"),
                        rs.getInt("stock"),
                        rs.getString("image_url"),
                        categorie
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return articles;
    }
}