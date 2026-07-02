package core;

public class SystemState {

    int totalPassengers;
    int totalRoutes;

    public SystemState() {

        totalPassengers = 0;
        totalRoutes = 0;
    }

    public void addPassenger() {

        totalPassengers++;
    }

    public void addRoute() {

        totalRoutes++;
    }

    public int getTotalPassengers() {

        return totalPassengers;
    }

    public int getTotalRoutes() {

        return totalRoutes;
    }
}