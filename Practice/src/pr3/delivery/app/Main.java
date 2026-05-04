package pr3.delivery.app;

import pr3.delivery.model.*;
import pr3.delivery.service.DeliveryService;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Engine engine1 = new Engine("Petrol", 150);
        Engine engine2 = new Engine("Diesel", 300);

        Car car = new Car("Toyota", 1000, engine1, 5);
        Truck truck = new Truck("Volvo", 2000, engine2, 5000);

        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(car);
        vehicles.add(truck);

        DeliveryService service = new DeliveryService();

        service.printAllVehicles(vehicles);
        service.calculateAllDeliveries(vehicles);

        System.out.println("Total cost: " + service.calculateTotalCost(vehicles));
    }
}