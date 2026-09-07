import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class TestBcrypt {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = "$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOnu";
        System.out.println("Matches: " + encoder.matches("admin123", hash));
        System.out.println("admin123 hashed: " + encoder.encode("admin123"));
    }
}
