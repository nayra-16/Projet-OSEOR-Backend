import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class QueryEntreprises {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/oseor_db", "postgres", "Shalom13");
            Statement stmt = conn.createStatement();
            
            ResultSet rs = stmt.executeQuery("SELECT id, name, official_site FROM entreprise WHERE name IN ('DIWA INTERNATIONAL', 'PGS', 'PLS')");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("official_site"));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
