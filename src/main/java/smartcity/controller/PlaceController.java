package smartcity.controller;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bson.Document;
import smartcity.dao.PlaceDao;
import smartcity.dao.PlaceFactory;
import smartcity.model.Place;
public class PlaceController {
    private static final String[] TYPES = {"hotel", "restaurant", "attraction", "university", "school", "library", "business"};
    public static void handle(Req req) throws IOException {
        if (req.method.equals("GET")) {
            String[] types = req.param("type").isEmpty() ? TYPES : req.param("type").split(",");
            List<Document> answer = new ArrayList<>();
            for (Place place : PlaceDao.list(types, req.param("q"))) {
                answer.add(place.toDocument());
            }
            req.sendList(answer);
        } else if (req.method.equals("POST") && req.needAdmin()) {
            add(req);
        } else if (req.method.equals("DELETE") && req.needAdmin() && req.parts.length > 2) {
            PlaceDao.delete(req.parts[2]);
            req.message(200, "Deleted.");
        }
    }
    private static void add(Req req) throws IOException {
        Document d = new Document("_id", UUID.randomUUID().toString());
        for (String field : new String[]{"type", "name", "description", "address", "extra"}) {
            d.append(field, req.text(field));
        }
        if (!java.util.Arrays.asList(TYPES).contains(d.getString("type"))) {
            req.message(400, "Unknown type.");
        } else if (d.getString("name").isEmpty() || d.getString("name").length() > 150) {
            req.message(400, "The name is required (150 characters at most).");
        } else if (d.getString("description").isEmpty() || d.getString("description").length() > 1000) {
            req.message(400, "The description is required (1000 characters at most).");
        } else {
            PlaceDao.add(PlaceFactory.create(d));
            req.message(201, "Added.");
        }
    }
}
