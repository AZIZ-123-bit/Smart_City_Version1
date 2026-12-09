package smartcity.model;
public class Attraction extends Place {
    public Attraction(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "attraction"; }
    public String describe() { return "Attraction, open: " + getExtra(); }
}
