import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdatePassword {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/oseor_db", "postgres", "Shalom13");
            PreparedStatement stmt = conn.prepareStatement("UPDATE users SET password=? WHERE email=?");
            stmt.setString(1, "$2a$10$5hY3hsf/RMKwjayoZ7TlVO4Dx7DASlPEG3iuF5O63QBeiYqie410y");
            stmt.setString(2, "admin@oseor.tg");
            int updated = stmt.executeUpdate();
            System.out.println("ROWS UPDATED: " + updated);
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
