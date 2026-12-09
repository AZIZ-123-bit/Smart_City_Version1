package smartcity.model;
public interface Bookable {
    void book(int quantity) throws NoSeatsException;
    void cancel(int quantity);
    int seatsLeft();
}
