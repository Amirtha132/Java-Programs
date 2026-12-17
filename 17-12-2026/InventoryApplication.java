//Q10. Product Inventory Management System
class Product {

    int productId;
    String name;
    double price;

    static double tax;

    
    static {
        tax = 18.0;
        System.out.println("Inventory Management System is Ready");
    }

   
    Product(int id, String n, double p) {
        productId = id;
        name = n;
        price = p;
    }

    
    void display() {
        double finalPrice = price + (price * tax / 100);

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: Rs. " + price);
        System.out.println("Final Price: Rs. " + finalPrice);
    }

    
    static void changeTax(double newTax) {
        tax = newTax;
    }

    
    static void calculatePrice(double price) {
        double finalPrice = price + (price * tax / 100);
        System.out.println("Final Price: Rs. " + finalPrice);
    }
}

public class InventoryApplication {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Tablet", 15000);

        System.out.println("\nInitial Tax: " + Product.tax + "%");

        System.out.println("\nProduct Details:");
        p1.display();
        System.out.println();

        p2.display();
        System.out.println();

        p3.display();

        
        Product.changeTax(12.0);

        System.out.println("\nUpdated Tax: " + Product.tax + "%");

        System.out.println("\nUpdated Product Prices:");
        p1.display();
        System.out.println();

        p2.display();
        System.out.println();

        p3.display();

        
        System.out.println("\nPrice Calculation Without Object:");
        Product.calculatePrice(10000);
    }
}
