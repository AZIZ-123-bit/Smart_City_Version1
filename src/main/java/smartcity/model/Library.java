package smartcity.model;
public class Library extends Place {
    public Library(String id, String name, String description, String address, String extra) {
        super(id, name, description, address, extra);
    }
    public String getType() { return "library"; }
    public String describe() { return "Library, open: " + getExtra(); }
}
