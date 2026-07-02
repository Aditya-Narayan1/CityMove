package models;

public class RouteMetrics {

    String routeId;
    int passengerCount;

    public RouteMetrics(String routeId) {

        this.routeId = routeId;
        this.passengerCount = 0;
    }

    public void addPassenger() {

        passengerCount++;
    }

    public int getPassengerCount() {

        return passengerCount;
    }

    public String getRouteId() {

        return routeId;
    }

    public String toString() {

        return "Route " + routeId + " Passenger Count: " + passengerCount;
    }
}