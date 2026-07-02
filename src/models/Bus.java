package models;

public class Bus {

    String busId;
    int capacity;
    int currentLoad;

    public Bus(String busId,int capacity){

        this.busId = busId;
        this.capacity = capacity;
        this.currentLoad = 0;
    }

    public boolean boardPassenger(){

        if(currentLoad < capacity){

            currentLoad++;
            return true;
        }

        return false;
    }
}