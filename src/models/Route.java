package models;

public class Route {

    String routeId;

    public Route(String routeId){

        this.routeId = routeId;
    }

    public String getRouteId(){
        return routeId;
    }

    public String toString(){

        return "Route : " + routeId;
    }
}