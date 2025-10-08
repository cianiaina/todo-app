/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package todoapp;

/**
 *
 * @author ASUS
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TacheDao {
    public static List<Tache> recupererToutesLesTaches() {
        List<Tache> taches = new ArrayList<>();

        try (Connection conn = Connexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT description,date_limite,priorite,terminee FROM taches")) {

            while (rs.next()) {
                Tache t = new Tache(
                        0,
                        rs.getString("description"),
                        rs.getString("date_limite"),
                        rs.getString("priorite"),
                        rs.getInt("terminee") == 1
                );
                taches.add(t);
                
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return taches;
    }
}
