import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class test_db {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/oseor_db", "postgres", "Shalom13");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT email, password, role FROM users WHERE email='admin@oseor.tg'");
            if (rs.next()) {
                System.out.println("USER FOUND: " + rs.getString("email"));
                System.out.println("HASH: " + rs.getString("password"));
            } else {
                System.out.println("USER NOT FOUND IN DB!");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
