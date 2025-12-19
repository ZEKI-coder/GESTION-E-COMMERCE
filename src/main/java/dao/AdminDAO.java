package dao;

import entity.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    // 🔐 LOGIN ADMIN
    public Admin login(String telephone, String password) {

        String sql = """
            SELECT * FROM admin
            WHERE telephone = ? AND password = ?
        """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, telephone);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Admin(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("telephone"),
                        rs.getString("password")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // login échoué
    }

    // ➕ AJOUTER ADMIN (optionnel)
    public void add(Admin admin) {

        String sql = """
            INSERT INTO admin (nom, telephone, password)
            VALUES (?, ?, ?)
        """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, admin.getNom());
            ps.setString(2, admin.getTelephone());
            ps.setString(3, admin.getPassword());

            ps.executeUpdate();
            System.out.println("✅ Admin ajouté");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🔎 TROUVER PAR TÉLÉPHONE
    public Admin getByTelephone(String telephone) {

        String sql = "SELECT * FROM admin WHERE telephone = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, telephone);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Admin(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("telephone"),
                        rs.getString("password")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
