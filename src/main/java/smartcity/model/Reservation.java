package smartcity.model;
public class Reservation {
    private String id;
    private String userId;
    private String eventId;
    private int quantity;
    private String code;
    public Reservation(String id, String userId, String eventId, int quantity, String code) {
        this.id = id;
        this.userId = userId;
        this.eventId = eventId;
        this.quantity = quantity;
        this.code = code;
    }
    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getEventId() { return eventId; }
    public int getQuantity() { return quantity; }
    public String getCode() { return code; }
}
