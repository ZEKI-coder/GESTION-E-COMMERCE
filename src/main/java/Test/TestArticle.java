package Test;

import dao.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestArticle {

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("🧪 TEST ARTICLE");
        System.out.println("====================================\n");

        // TEST 1 : Insérer un article
        testInsert();

        // TEST 2 : Lire les articles
        testSelect();
    }

    private static void testInsert() {
        System.out.println("📋 TEST 1 : Insertion d'un article");
        System.out.println("-----------------------------------");

        String sql = "INSERT INTO article (nom, description, prix, stock, statut) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "Test Article");
            ps.setString(2, "Ceci est un test");
            ps.setDouble(3, 10000.00);
            ps.setInt(4, 5);
            ps.setString(5, "DISPONIBLE");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Article inséré avec succès !");
            } else {
                System.out.println("❌ Échec de l'insertion");
            }

        } catch (Exception e) {
            System.err.println("❌ ERREUR lors de l'insertion :");
            e.printStackTrace();
        }

        System.out.println();
    }

    private static void testSelect() {
        System.out.println("📋 TEST 2 : Lecture des articles");
        System.out.println("-----------------------------------");

        String sql = "SELECT * FROM article";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int count = 0;

            while (rs.next()) {
                count++;
                System.out.println("Article " + count + ":");
                System.out.println("   ID: " + rs.getLong("id"));
                System.out.println("   Nom: " + rs.getString("nom"));
                System.out.println("   Prix: " + rs.getDouble("prix"));
                System.out.println("   Stock: " + rs.getInt("stock"));
                System.out.println();
            }

            if (count == 0) {
                System.out.println("⚠️ Aucun article trouvé dans la base");
            } else {
                System.out.println("✅ Total : " + count + " article(s)");
            }

        } catch (Exception e) {
            System.err.println("❌ ERREUR lors de la lecture :");
            e.printStackTrace();
        }
    }
}