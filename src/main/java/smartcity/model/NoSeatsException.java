package smartcity.model;
public class NoSeatsException extends Exception {
    public NoSeatsException(int left) {
        super("Not enough tickets. Only " + left + " left.");
    }
}
