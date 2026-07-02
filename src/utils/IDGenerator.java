package utils;

public class IDGenerator {

    static int passengerCounter = 1;

    public static String generatePassengerId() {

        String id = "P" + passengerCounter;
        passengerCounter++;

        return id;
    }
}