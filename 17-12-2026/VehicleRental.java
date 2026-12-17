//Q7. Vehicle Rental Management System
class Vehicle {

    int regNo;
    String type;

    static int totalVehicles = 0;

    
    Vehicle(int no, String t) {
        regNo = no;
        type = t;
        totalVehicles++;
    }

    
    void display() {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Vehicle Type: " + type);
    }

    
    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    
    static void compareCategory(Vehicle v1, Vehicle v2) {
        if (v1.type.equals(v2.type)) {
            System.out.println("Same Vehicle Category");
        } else {
            System.out.println("Different Vehicle Category");
        }
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");

        System.out.println("Vehicle Details:");

        v1.display();
        System.out.println();

        v2.display();
        System.out.println();

        v3.display();
        System.out.println();

       
        Vehicle.displayCount();

        
        System.out.println("\nCategory Comparison:");

        Vehicle.compareCategory(v1, v2);
        Vehicle.compareCategory(v1, v3);
    }
}
