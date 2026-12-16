//3.Vehicle Rental
class Vehicle {
    String regNo;
    String brand;
    double rent;

    
    Vehicle(String regNo, String brand, double rent) {
        System.out.println("Vehicle constructor called");
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
    }

    Vehicle() {
        System.out.println("Default Vehicle constructor called");
        regNo = "Not Assigned";
        brand = "Unknown";
        rent = 0;
    }

    
    Vehicle(Vehicle v) {
        System.out.println("Copy Vehicle constructor called");
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    
    Car(String regNo, String brand, double rent, int seats, boolean ac) {
        super(regNo, brand, rent);
        System.out.println("Car constructor called");
        this.seats = seats;
        this.ac = ac;
    }

    
    Car() {
        super();
        System.out.println("Default Car constructor called");
        seats = 0;
        ac = false;
    }

    
    Car(Car c) {
        super(c);
        System.out.println("Copy Car constructor called");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + (total * 0.10);
        }

        return total;
    }

    void display() {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per day: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        System.out.println("1. Fully specified car");
        Car c1 = new Car("TN38AB1234", "Toyota", 2000, 5, true);
        c1.display();

        System.out.println("\n2. Placeholder car");
        Car c2 = new Car();
        c2.display();

        System.out.println("\n3. Copy of existing car");
        Car c3 = new Car(c1);
        c3.display();

        System.out.println("\nRent for 3 days: " + c1.calculateRent(3));
    }
}
