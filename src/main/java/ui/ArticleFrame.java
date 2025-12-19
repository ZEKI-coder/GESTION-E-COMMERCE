package ui;

import dao.ArticleDAO;
import dao.Database;
import entity.Article;
import entity.Categorie;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

public class ArticleFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private ArticleDAO articleDAO = new ArticleDAO();

    public ArticleFrame() {
        setTitle("Gestion des Articles");
        setSize(900, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Table
        model = new DefaultTableModel(
                new String[]{"ID", "Nom", "Description", "Prix", "Stock", "Image URL", "Catégorie ID"}, 0
        );
        table = new JTable(model);
        loadArticles();

        // Boutons
        JButton btnAdd = new JButton("➕ Ajouter");
        JButton btnDelete = new JButton("❌ Supprimer");

        btnAdd.addActionListener(e -> ajouterArticle());
        btnDelete.addActionListener(e -> supprimerArticle());

        JPanel panelButtons = new JPanel();
        panelButtons.add(btnAdd);
        panelButtons.add(btnDelete);

        add(panelButtons, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadArticles() {
        model.setRowCount(0);
        List<Article> articles = articleDAO.getAll();

        for (Article a : articles) {
            model.addRow(new Object[]{
                    a.getId(),
                    a.getNom(),
                    a.getDescription(),
                    a.getPrix(),
                    a.getStock(),
                    a.getImageUrl(),
                    a.getCategorie() != null ? a.getCategorie().getId() : ""
            });
        }
    }

    private void ajouterArticle() {
        try {
            String nom = JOptionPane.showInputDialog(this, "Nom de l'article :");
            if (nom == null || nom.trim().isEmpty()) return;

            String description = JOptionPane.showInputDialog(this, "Description :");

            String prixStr = JOptionPane.showInputDialog(this, "Prix :");
            if (prixStr == null || prixStr.trim().isEmpty()) return;
            BigDecimal prix = new BigDecimal(prixStr);

            String stockStr = JOptionPane.showInputDialog(this, "Stock :");
            if (stockStr == null || stockStr.trim().isEmpty()) return;
            int stock = Integer.parseInt(stockStr);

            String imageUrl = JOptionPane.showInputDialog(this, "URL de l'image (optionnel) :");

            // Afficher les catégories
            String categoriesDisponibles = afficherCategoriesDisponibles();

            String categorieStr = JOptionPane.showInputDialog(this,
                    categoriesDisponibles + "\nEntrez l'ID de la catégorie :");
            if (categorieStr == null || categorieStr.trim().isEmpty()) return;
            int categorieId = Integer.parseInt(categorieStr);

            Categorie categorie = new Categorie();
            categorie.setId(categorieId);

            Article a = new Article(
                    0,
                    nom,
                    description,
                    prix,
                    stock,
                    imageUrl,
                    categorie
            );

            articleDAO.add(a);
            loadArticles();

            JOptionPane.showMessageDialog(this,
                    "✅ Article ajouté avec succès !",
                    "Succès",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "❌ Erreur : valeurs numériques invalides !",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "❌ Erreur lors de l'ajout : " + e.getMessage(),
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Afficher les catégories
    private String afficherCategoriesDisponibles() {
        StringBuilder sb = new StringBuilder("📋 Catégories disponibles :\n\n");

        String sql = "SELECT id, nom FROM categorie";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean hasCategories = false;

            while (rs.next()) {
                hasCategories = true;
                sb.append(rs.getInt("id"))
                        .append(" - ")
                        .append(rs.getString("nom"))
                        .append("\n");
            }

            if (!hasCategories) {
                sb.append("⚠️ Aucune catégorie disponible.\n");
                sb.append("Créez d'abord des catégories !");
            }

        } catch (Exception e) {
            sb.append("❌ Erreur lors de la récupération des catégories");
            e.printStackTrace();
        }

        return sb.toString();
    }

    private void supprimerArticle() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int id = (int) model.getValueAt(row, 0);
            articleDAO.delete(id);
            loadArticles();
        } else {
            JOptionPane.showMessageDialog(this, "Sélectionnez un article !");
        }
    }
}
