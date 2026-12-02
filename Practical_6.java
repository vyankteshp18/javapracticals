// Practical 6: Vehicle Management System
// Uses package "vehicle" (folder: Practicals/vehicle) which contains
// Vehicle (abstract), Car, Bike and Truck classes.
import vehicle.*;

public class Practical_6 {
    public static void main(String[] args) {
        System.out.println("===== VEHICLE MANAGEMENT SYSTEM =====");
        System.out.println();

        // Parent class reference holding child class objects
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("Toyota", "Innova", 7);
        vehicles[1] = new Bike("Honda", "Shine", 55);
        vehicles[2] = new Truck("Tata", "407", 5);

        // Dynamic method dispatch: method is chosen at runtime
        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].displayDetails();
            System.out.println();
        }
    }
}
