package smartcity.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import smartcity.model.User;
public class UserDao {
    private static User toUser(ResultSet rs) throws SQLException {
        return new User(rs.getString("id"), rs.getString("full_name"), rs.getString("email"), rs.getString("role"),
                rs.getString("salt"), rs.getString("password_hash"));
    }
    public static void add(User user) throws SQLException {
        try (Connection c = Database.getInstance().sql();
             PreparedStatement s = c.prepareStatement("INSERT INTO users (id, full_name, email, salt, password_hash, role) VALUES (?, ?, ?, ?, ?, ?)")) {
            s.setString(1, user.getId());
            s.setString(2, user.getFullName());
            s.setString(3, user.getEmail());
            s.setString(4, user.getSalt());
            s.setString(5, user.getPasswordHash());
            s.setString(6, user.getRole());
            s.executeUpdate();
        }
    }
    public static User findByEmail(String email) throws SQLException {
        return findOne("email", email);
    }
    public static User findById(String id) throws SQLException {
        return findOne("id", id);
    }
    private static User findOne(String column, String value) throws SQLException {
        try (Connection c = Database.getInstance().sql();
             PreparedStatement s = c.prepareStatement("SELECT * FROM users WHERE " + column + " = ?")) {
            s.setString(1, value);
            ResultSet rs = s.executeQuery();
            return rs.next() ? toUser(rs) : null;
        }
    }
    public static List<User> list() throws SQLException {
        List<User> users = new ArrayList<>();
        try (Connection c = Database.getInstance().sql(); PreparedStatement s = c.prepareStatement("SELECT * FROM users ORDER BY full_name")) {
            ResultSet rs = s.executeQuery();
            while (rs.next()) {
                users.add(toUser(rs));
            }
        }
        return users;
    }
    public static long count() throws SQLException {
        try (Connection c = Database.getInstance().sql(); PreparedStatement s = c.prepareStatement("SELECT COUNT(*) FROM users")) {
            ResultSet rs = s.executeQuery();
            rs.next();
            return rs.getLong(1);
        }
    }
    public static void delete(String id) throws SQLException {
        try (Connection c = Database.getInstance().sql()) {
            c.setAutoCommit(false);
            try (PreparedStatement back = c.prepareStatement("UPDATE events SET reserved = reserved - (SELECT SUM(quantity) FROM reservations " +
                    "WHERE event_id = events.id AND user_id = ? AND status = 'CONFIRMED') " +
                    "WHERE id IN (SELECT event_id FROM reservations WHERE user_id = ? AND status = 'CONFIRMED')");
                 PreparedStatement del = c.prepareStatement("DELETE FROM users WHERE id = ?")) {
                back.setString(1, id);
                back.setString(2, id);
                back.executeUpdate();
                del.setString(1, id);
                del.executeUpdate();
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
