package services;

import ds.CustomHashTable;
import models.Bus;

public class BusService {

    CustomHashTable buses = new CustomHashTable(30);

    public void registerBus(String busId, int capacity) {

        Bus bus = new Bus(busId, capacity);

        buses.put(busId, bus);
    }

    public void printBuses() {

        buses.printTable();
    }

    public Bus getBus(String busId) {

        return (Bus) buses.get(busId);
    }
}