package smartcity.dao;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import smartcity.model.Place;
public class PlaceDao {
    public static List<Place> list(String[] types, String word) {
        List<Place> result = new ArrayList<>();
        for (String type : types) {
            List<Document> docs = Database.getInstance().places.find(Filters.eq("type", type)).sort(Sorts.ascending("name")).into(new ArrayList<>());
            for (Document d : docs) {
                result.add(PlaceFactory.create(d));
            }
        }
        return Search.filter(result, word);
    }
    public static void add(Place place) {
        Database.getInstance().places.insertOne(place.toDocument());
    }
    public static void delete(String id) {
        Database.getInstance().places.deleteOne(Filters.eq("_id", id));
    }
}
