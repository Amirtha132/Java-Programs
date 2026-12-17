//Q5. Online Shopping Cart System
class OnlineStore {

    int products = 0;
    static int totalProducts = 0;

    void addProducts(int n) {
        products = products + n;
        totalProducts = totalProducts + n;
    }

    void display() {
        System.out.println("Products in Cart: " + products);
    }

    static void displayTotal() {
        System.out.println("Total Products: " + totalProducts);
    }
}

public class ShoppingApplication {
    public static void main(String[] args) {

        OnlineStore c1 = new OnlineStore();
        OnlineStore c2 = new OnlineStore();
        OnlineStore c3 = new OnlineStore();

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        System.out.println("Customer 1:");
        c1.display();

        System.out.println("Customer 2:");
        c2.display();

        System.out.println("Customer 3:");
        c3.display();

        OnlineStore.displayTotal();
    }
}
