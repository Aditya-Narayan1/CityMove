package services;

import models.Route;
import ds.CustomHashTable;

public class RouteService {

    CustomHashTable routes = new CustomHashTable(20);

    public void createRoute(String routeId){

        Route route = new Route(routeId);

        routes.put(routeId,route);
    }

    public void printRoutes(){

        routes.printTable();
    }
}