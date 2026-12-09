package smartcity.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import smartcity.model.NoSeatsException;
import smartcity.model.Reservation;
import smartcity.model.SportEvent;
public class ReservationDao {
    public static void book(SportEvent event, Reservation r) throws SQLException, NoSeatsException {
        try (Connection c = Database.getInstance().sql()) {
            c.setAutoCommit(false);
            try (PreparedStatement take = c.prepareStatement("UPDATE events SET reserved = reserved + ? WHERE id = ? AND reserved + ? <= capacity");
                 PreparedStatement save = c.prepareStatement("INSERT INTO reservations (id, user_id, event_id, quantity, status, code) VALUES (?, ?, ?, ?, 'CONFIRMED', ?)")) {
                take.setInt(1, r.getQuantity());
                take.setString(2, r.getEventId());
                take.setInt(3, r.getQuantity());
                if (take.executeUpdate() == 0) {
                    c.rollback();
                    throw new NoSeatsException(EventDao.find(r.getEventId()).seatsLeft());
                }
                save.setString(1, r.getId());
                save.setString(2, r.getUserId());
                save.setString(3, r.getEventId());
                save.setInt(4, r.getQuantity());
                save.setString(5, r.getCode());
                save.executeUpdate();
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
    public static List<Document> ofUser(String userId) throws SQLException {
        List<Document> list = new ArrayList<>();
        try (Connection c = Database.getInstance().sql();
             PreparedStatement s = c.prepareStatement("SELECT r.id AS rid, r.quantity AS qty, r.status AS state, r.code AS rcode, e.* " +
                     "FROM reservations r JOIN events e ON e.id = r.event_id WHERE r.user_id = ?")) {
            s.setString(1, userId);
            ResultSet rs = s.executeQuery();
            while (rs.next()) {
                list.add(new Document("_id", rs.getString("rid")).append("quantity", rs.getInt("qty")).append("status", rs.getString("state"))
                        .append("code", rs.getString("rcode")).append("title", rs.getString("title")).append("date", rs.getString("event_date"))
                        .append("place", rs.getString("venue")));
            }
        }
        return list;
    }
    public static boolean cancel(String id, String userId) throws SQLException {
        try (Connection c = Database.getInstance().sql()) {
            c.setAutoCommit(false);
            try (PreparedStatement back = c.prepareStatement("UPDATE events t JOIN reservations r ON r.event_id = t.id " +
                    "SET t.reserved = t.reserved - r.quantity WHERE r.id = ? AND r.user_id = ? AND r.status = 'CONFIRMED'");
                 PreparedStatement mark = c.prepareStatement("UPDATE reservations SET status = 'CANCELLED' WHERE id = ? AND user_id = ? AND status = 'CONFIRMED'")) {
                back.setString(1, id);
                back.setString(2, userId);
                back.executeUpdate();
                mark.setString(1, id);
                mark.setString(2, userId);
                boolean changed = mark.executeUpdate() > 0;
                c.commit();
                return changed;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
