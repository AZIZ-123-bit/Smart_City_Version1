package smartcity.model;
public class Restaurant extends Place {
    public Restaurant(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "restaurant"; }
    public String describe() { return "Restaurant, cuisine: " + getExtra(); }
}
