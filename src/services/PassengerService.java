package services;

import ds.CustomHashTable;
import models.Passenger;

public class PassengerService {

    CustomHashTable passengers = new CustomHashTable(50);

    public void registerPassenger(String id,String name,String source,String dest){

        Passenger p = new Passenger(id,name,source,dest);

        passengers.put(id,p);
    }

    public void printPassengers(){

        passengers.printTable();
    }
}