package dao;

import entity.Categorie;
import java.sql.*;
import java.util.*;

public class CategorieDAO {

    public List<Categorie> getAll() throws SQLException {
        List<Categorie> list = new ArrayList<>();
        String sql = "SELECT * FROM categorie";

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Categorie(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("categorie")

                ));
            }
        }
        return list;
    }
}
