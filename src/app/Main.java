package app;

import java.util.Scanner;
import services.PassengerService;
import services.RouteService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PassengerService passengerService = new PassengerService();
        RouteService routeService = new RouteService();

        int choice;

        do {

            System.out.println("\n-----CityMove Menu-----");
            System.out.println("1. Add Passenger");
            System.out.println("2. Show Passengers");
            System.out.println("3. Add Route");
            System.out.println("4. Show Routes");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Passenger ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Source Stop: ");
                    String source = sc.nextLine();

                    System.out.print("Destination Stop: ");
                    String dest = sc.nextLine();

                    passengerService.registerPassenger(id, name, source, dest);

                    System.out.println("Passenger added!");

                    break;

                case 2:

                    passengerService.printPassengers();
                    break;

                case 3:

                    System.out.print("Route ID: ");
                    String routeId = sc.nextLine();

                    routeService.createRoute(routeId);

                    System.out.println("Route added!");
                    break;

                case 4:

                    routeService.printRoutes();
                    break;

            }

        } while(choice != 5);

        sc.close();
    }
}