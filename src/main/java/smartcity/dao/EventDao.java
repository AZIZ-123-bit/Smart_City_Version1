package smartcity.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import smartcity.model.SportEvent;
public class EventDao {
    static SportEvent toEvent(ResultSet rs) throws SQLException {
        return new SportEvent(rs.getString("id"), rs.getString("title"), rs.getString("sport"), rs.getString("venue"),
                rs.getString("event_date"), rs.getInt("capacity"), rs.getInt("reserved"));
    }
    public static List<SportEvent> list(String word) throws SQLException {
        List<SportEvent> events = new ArrayList<>();
        try (Connection c = Database.getInstance().sql(); PreparedStatement s = c.prepareStatement("SELECT * FROM events ORDER BY event_date")) {
            ResultSet rs = s.executeQuery();
            while (rs.next()) {
                events.add(toEvent(rs));
            }
        }
        return Search.filter(events, word);
    }
    public static SportEvent find(String id) throws SQLException {
        try (Connection c = Database.getInstance().sql(); PreparedStatement s = c.prepareStatement("SELECT * FROM events WHERE id = ?")) {
            s.setString(1, id);
            ResultSet rs = s.executeQuery();
            return rs.next() ? toEvent(rs) : null;
        }
    }
    public static long count() throws SQLException {
        try (Connection c = Database.getInstance().sql(); PreparedStatement s = c.prepareStatement("SELECT COUNT(*) FROM events")) {
            ResultSet rs = s.executeQuery();
            rs.next();
            return rs.getLong(1);
        }
    }
    public static void add(SportEvent e) throws SQLException {
        try (Connection c = Database.getInstance().sql();
             PreparedStatement s = c.prepareStatement("INSERT INTO events (id, title, sport, venue, event_date, capacity, reserved) VALUES (?, ?, ?, ?, ?, ?, 0)")) {
            s.setString(1, e.getId());
            s.setString(2, e.getTitle());
            s.setString(3, e.getSport());
            s.setString(4, e.getVenue());
            s.setString(5, e.getDate());
            s.setInt(6, e.getCapacity());
            s.executeUpdate();
        }
    }
    public static void delete(String id) throws SQLException {
        try (Connection c = Database.getInstance().sql(); PreparedStatement s = c.prepareStatement("DELETE FROM events WHERE id = ?")) {
            s.setString(1, id);
            s.executeUpdate();
        }
    }
}
