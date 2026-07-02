package core;

import services.PassengerService;
import services.RouteService;

public class TransportEngine {

    public PassengerService passengerService;
    public RouteService routeService;

    public TransportEngine() {
        passengerService = new PassengerService();
        routeService = new RouteService();
    }

}