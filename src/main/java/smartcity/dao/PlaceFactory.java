package smartcity.dao;
import org.bson.Document;
import smartcity.model.*;
public class PlaceFactory {
    public static Place create(Document d) {
        String type = d.getString("type");
        String id = d.getString("_id");
        String name = d.getString("name");
        String description = d.getString("description");
        String address = d.getString("address");
        String extra = d.getString("extra");
        if (type.equals("hotel")) return new Hotel(id, name, description, address, extra);
        if (type.equals("restaurant")) return new Restaurant(id, name, description, address, extra);
        if (type.equals("attraction")) return new Attraction(id, name, description, address, extra);
        if (type.equals("university")) return new University(id, name, description, address, extra);
        if (type.equals("school")) return new School(id, name, description, address, extra);
        if (type.equals("library")) return new Library(id, name, description, address, extra);
        if (type.equals("business")) return new Business(id, name, description, address, extra);
        return null;
    }
}
