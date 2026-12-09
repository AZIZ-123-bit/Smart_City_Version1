package smartcity.model;
import org.bson.Document;
public class SportEvent implements Bookable, Searchable {
    private String id;
    private String title;
    private String sport;
    private String venue;
    private String date;
    private int capacity;
    private int reserved;
    public SportEvent(String id, String title, String sport, String venue, String date, int capacity, int reserved) {
        this.id = id;
        this.title = title;
        this.sport = sport;
        this.venue = venue;
        this.date = date;
        this.capacity = capacity;
        this.reserved = reserved;
    }
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getSport() { return sport; }
    public String getVenue() { return venue; }
    public String getDate() { return date; }
    public int getCapacity() { return capacity; }
    public int getReserved() { return reserved; }
    public int seatsLeft() { return capacity - reserved; }
    public void book(int quantity) throws NoSeatsException {
        if (quantity > seatsLeft()) {
            throw new NoSeatsException(seatsLeft());
        }
        reserved = reserved + quantity;
    }
    public void cancel(int quantity) {
        reserved = Math.max(0, reserved - quantity);
    }
    public boolean matches(String word) {
        String text = (title + " " + sport + " " + venue).toLowerCase();
        return text.contains(word.toLowerCase());
    }
    public Document toDocument() {
        Document doc = new Document("_id", id);
        doc.append("title", title).append("sport", sport).append("venue", venue).append("date", date);
        doc.append("capacity", capacity).append("reserved", reserved).append("left", seatsLeft());
        return doc;
    }
}
