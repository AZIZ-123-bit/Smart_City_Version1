package smartcity.model;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.UUID;
import org.bson.Document;
public class User {
    private String id;
    private String fullName;
    private String email;
    private String role;
    private String salt;
    private String passwordHash;
    public User(String id, String fullName, String email, String role, String salt, String passwordHash) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.salt = salt;
        this.passwordHash = passwordHash;
    }
    public static User create(String fullName, String email, String password, String role) {
        String salt = UUID.randomUUID().toString();
        return new User(UUID.randomUUID().toString(), fullName, email, role, salt, hash(password, salt));
    }
    private static String hash(String password, String salt) {
        try {
            byte[] bytes = MessageDigest.getInstance("SHA-256").digest((salt + password).getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : bytes) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public boolean passwordIs(String password) { return hash(password, salt).equals(passwordHash); }
    public boolean isAdmin() { return role.equals("ADMIN"); }
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getSalt() { return salt; }
    public String getPasswordHash() { return passwordHash; }
    public Document toDocument() {
        return new Document("_id", id).append("fullName", fullName).append("email", email).append("role", role);
    }
}
