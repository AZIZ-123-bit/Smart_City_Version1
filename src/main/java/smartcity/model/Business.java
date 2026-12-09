package smartcity.model;
public class Business extends Place {
    public Business(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "business"; }
    public String describe() { return "Business, sector: " + getExtra(); }
}
