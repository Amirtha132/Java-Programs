//Question 5: Vehicle Control Application
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing");
    }
}

class PetrolCar extends Vehicle {

    
    public void startEngine() {
        System.out.println("Petrol engine started");
    }

    
    public double calculateMileage() {
        return 15.5;
    }

    
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    
    public void startEngine() {
        System.out.println("Electric motor started");
    }

   
    public double calculateMileage() {
        return 8.5;
    }

    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

   
    public void startEngine() {
        System.out.println("Petrol and Electric engine started");
    }

    
    public double calculateMileage() {
        return 22.5;
    }

  
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class VehicleMain {

    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();

        System.out.println();

        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();

        System.out.println();

        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();

        System.out.println();

        v.serviceVehicle();
    }
}
