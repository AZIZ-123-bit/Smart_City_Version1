package smartcity.model;
public class School extends Place {
    public School(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "school"; }
    public String describe() { return "Education, level: " + getExtra(); }
}
