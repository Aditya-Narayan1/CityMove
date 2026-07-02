package exceptions;

public class BusCapacityExceededException extends RuntimeException {

    public BusCapacityExceededException(String message) {

        super(message);
    }
}