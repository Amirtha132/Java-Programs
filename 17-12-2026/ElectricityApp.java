//Q6. Electricity Billing System
class ElectricityBoard {

    int consumerNo;
    int units;

    static double price = 5.50;

    ElectricityBoard(int no, int u) {
        consumerNo = no;
        units = u;
    }

    
    void displayBill() {
        System.out.println("Consumer Number: " + consumerNo);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs. " + (units * price));
    }

    
    static void changeRate(double newRate) {
        price = newRate;
    }

    
    static void calculateBill(int units) {
        System.out.println("Bill Amount: Rs. " + (units * price));
    }
}

public class ElectricityApp {
    public static void main(String[] args) {

        ElectricityBoard c1 = new ElectricityBoard(101, 100);
        ElectricityBoard c2 = new ElectricityBoard(102, 200);
        ElectricityBoard c3 = new ElectricityBoard(103, 150);

        System.out.println("Initial Electricity Rate: Rs. " + ElectricityBoard.price);

        System.out.println("\nConsumer Details:");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        
        ElectricityBoard.changeRate(7.00);

        System.out.println("\nUpdated Electricity Rate: Rs. " + ElectricityBoard.price);

        System.out.println("\nUpdated Consumer Bills:");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        
        System.out.println("\nBill for 50 Units:");
        ElectricityBoard.calculateBill(50);
    }
}
