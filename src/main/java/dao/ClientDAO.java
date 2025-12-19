package dao;

import dao.Database;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {

    public List<Object[]> getClientsAvecCommandes() {

        List<Object[]> list = new ArrayList<>();

        String sql = """
            SELECT 
                c.id,
                c.nom,
                c.prenom,
                c.whatsapp,
                c.telephone,
                cmd.lieu_livraison,
                COUNT(cmd.id) AS nb_commandes
            FROM client c
            JOIN commande cmd ON cmd.client_id = c.id
            GROUP BY 
                c.id, c.nom, c.prenom, c.whatsapp, c.telephone, cmd.lieu_livraison
            ORDER BY nb_commandes DESC
        """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("whatsapp"),
                        rs.getString("telephone"),
                        rs.getString("lieu_livraison"),
                        rs.getInt("nb_commandes")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
