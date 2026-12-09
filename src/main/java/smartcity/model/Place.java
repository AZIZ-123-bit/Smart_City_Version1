package smartcity.model;
import org.bson.Document;
public abstract class Place implements Searchable {
    private String id;
    private String name;
    private String description;
    private String address;
    private String extra;
    public Place(String id, String name, String description, String address, String extra) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.address = address;
        this.extra = extra;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getAddress() { return address; }
    public String getExtra() { return extra; }
    public abstract String getType();
    public abstract String describe();
    public boolean matches(String word) {
        String text = (name + " " + description + " " + address).toLowerCase();
        return text.contains(word.toLowerCase());
    }
    public Document toDocument() {
        Document doc = new Document();
        doc.append("_id", id).append("type", getType()).append("name", name);
        doc.append("description", description).append("address", address).append("extra", extra);
        doc.append("summary", describe());
        return doc;
    }
}
