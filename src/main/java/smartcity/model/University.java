package smartcity.model;
public class University extends Place {
    public University(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "university"; }
    public String describe() { return "University, degrees: " + getExtra(); }
}
