package smartcity.model;
public class Hotel extends Place {
    public Hotel(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "hotel"; }
    public String describe() { return "Hotel, price: " + getExtra(); }
}
