package smartcity.controller;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bson.Document;
import smartcity.dao.EventDao;
import smartcity.dao.ReservationDao;
import smartcity.model.NoSeatsException;
import smartcity.model.Reservation;
import smartcity.model.SportEvent;
public class EventController {
    public static void handle(Req req) throws Exception {
        if (req.parts[1].equals("reservations")) {
            reservations(req);
        } else if (req.method.equals("GET")) {
            List<Document> answer = new ArrayList<>();
            for (SportEvent event : EventDao.list(req.param("q"))) {
                answer.add(event.toDocument());
            }
            req.sendList(answer);
        } else if (req.method.equals("POST") && req.parts.length == 4) {
            book(req);
        } else if (req.method.equals("POST") && req.needAdmin()) {
            add(req);
        } else if (req.method.equals("DELETE") && req.needAdmin() && req.parts.length > 2) {
            EventDao.delete(req.parts[2]);
            req.message(200, "Deleted.");
        }
    }
    private static void add(Req req) throws Exception {
        Integer capacity = number(req.text("capacity"));
        if (req.text("title").isEmpty() || req.text("sport").isEmpty() || req.text("venue").isEmpty() || req.text("date").isEmpty()) {
            req.message(400, "All the fields are required.");
        } else if (capacity == null || capacity < 1 || capacity > 100000) {
            req.message(400, "The number of tickets must be from 1 to 100000.");
        } else {
            EventDao.add(new SportEvent(UUID.randomUUID().toString(), req.text("title"), req.text("sport"), req.text("venue"), req.text("date"), capacity, 0));
            req.message(201, "Added.");
        }
    }
    private static void book(Req req) throws Exception {
        if (!req.needLogin()) {
            return;
        }
        SportEvent event = EventDao.find(req.parts[2]);
        Integer quantity = number(req.text("quantity"));
        if (event == null) {
            req.message(404, "Event not found.");
        } else if (quantity == null || quantity < 1 || quantity > 6) {
            req.message(400, "You can reserve 1 to 6 tickets.");
        } else {
            try {
                String code = "SC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                ReservationDao.book(event, new Reservation(UUID.randomUUID().toString(), req.user.getId(), event.getId(), quantity, code));
                req.send(201, new Document("code", code).toJson());
            } catch (NoSeatsException e) {
                req.message(409, e.getMessage());
            }
        }
    }
    private static void reservations(Req req) throws Exception {
        if (!req.needLogin()) {
            return;
        }
        if (req.method.equals("GET")) {
            req.sendList(ReservationDao.ofUser(req.user.getId()));
        } else if (req.method.equals("DELETE") && req.parts.length > 2) {
            if (ReservationDao.cancel(req.parts[2], req.user.getId())) {
                req.message(200, "Cancelled.");
            } else {
                req.message(404, "Reservation not found or already cancelled.");
            }
        }
    }
    private static Integer number(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
