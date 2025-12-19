package Test;

import dao.Database;
import java.sql.Connection;

public class TestSimple {

    public static void main(String[] args) {
        System.out.println("🔄 Test de connexion en cours...\n");

        Connection conn = Database.getConnection();

        if (conn != null) {
            System.out.println("\n✅✅✅ CONNEXION RÉUSSIE ! ✅✅✅");
            System.out.println("📊 Base de données : shop_db");
            System.out.println("🌐 Serveur : localhost:3306");
        } else {
            System.out.println("\n❌❌❌ CONNEXION ÉCHOUÉE ! ❌❌❌");
            System.out.println("\n🔍 Vérifiez que :");
            System.out.println("   1. MySQL est démarré (XAMPP/WAMP)");
            System.out.println("   2. La base 'shop_db' existe");
            System.out.println("   3. Le mot de passe est correct");
        }
    }
}
