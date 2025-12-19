package dao;

import entity.Client;
import entity.Commande;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class CommandeDAO {

    // =========================
    // 📋 TOUTES LES COMMANDES
    // =========================
    public List<Commande> getAll() {

        List<Commande> list = new ArrayList<>();

        String sql = """
            SELECT 
                cmd.id,
                cmd.total,
                cmd.statut,
                cmd.date_commande,
                cmd.lieu_livraison,
                c.id AS client_id,
                c.nom,
                c.prenom,
                c.whatsapp,
                c.telephone
            FROM commande cmd
            JOIN client c ON c.id = cmd.client_id
            ORDER BY cmd.date_commande DESC
        """;

        try (Connection cn = Database.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Client client = new Client(
                        rs.getInt("client_id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("whatsapp"),
                        rs.getString("telephone")
                );

                Commande cmd = new Commande(
                        rs.getInt("id"),
                        client,
                        rs.getBigDecimal("total"),
                        rs.getString("statut"),
                        rs.getDate("date_commande"),
                        rs.getString("lieu_livraison")
                );

                list.add(cmd);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // ➕ AJOUTER COMMANDE
    // =========================
    public int add(Commande commande) {

        String sql = """
            INSERT INTO commande
            (client_id, total, statut, date_commande, lieu_livraison)
            VALUES (?, ?, ?, NOW(), ?)
        """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, commande.getClient().getId());
            ps.setBigDecimal(2, commande.getTotal());
            ps.setString(3, commande.getStatut());
            ps.setString(4, commande.getLieuLivraison());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // ✅ ID commande créée
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }

    // =========================
    // 🔄 MODIFIER STATUT
    // =========================
    public void updateStatut(int id, String statut) {

        String sql = "UPDATE commande SET statut = ? WHERE id = ?";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, statut);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateTotal(int commandeId, BigDecimal total) {
    }
}
