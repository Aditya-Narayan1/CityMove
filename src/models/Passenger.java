package models;

public class Passenger {

    String passengerId;
    String name;
    String sourceStop;
    String destinationStop;

    public Passenger(String passengerId,String name,String sourceStop,String destinationStop){

        this.passengerId = passengerId;
        this.name = name;
        this.sourceStop = sourceStop;
        this.destinationStop = destinationStop;
    }

    public String getPassengerId(){
        return passengerId;
    }

    public String toString(){

        return passengerId + " " + name + " " + sourceStop + " -> " + destinationStop;
    }
}