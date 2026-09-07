import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class CheckAdmin {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/oseor_db", "postgres", "Shalom13");
            Statement stmt = conn.createStatement();
            
            ResultSet rsCount = stmt.executeQuery("SELECT count(*) FROM users");
            if (rsCount.next()) {
                System.out.println("TOTAL USERS: " + rsCount.getInt(1));
            }
            
            ResultSet rs = stmt.executeQuery("SELECT email, password, role FROM users WHERE email='admin@oseor.tg'");
            if (rs.next()) {
                System.out.println("USER EXISTS: YES");
                System.out.println("ROLE: " + rs.getString("role"));
                String pwd = rs.getString("password");
                System.out.println("PASSWORD NULL: " + (pwd == null ? "YES" : "NO"));
                if (pwd != null) {
                    System.out.println("PASSWORD LENGTH: " + pwd.length());
                    System.out.println("PASSWORD PREFIX: " + pwd.substring(0, 7));
                }
            } else {
                System.out.println("USER EXISTS: NO");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
