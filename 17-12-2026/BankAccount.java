//Q2. Bank Account Management System
class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest: " + calculateInterest());
        System.out.println();
    }

    double calculateInterest() {
        return balance * interestRate / 100;
    }

    static void setInterestRate(double rate) {
        interestRate = rate;
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Before Interest Rate Change:");
        a1.display();
        a2.display();

        BankAccount.setInterestRate(8.0);

        System.out.println("After Interest Rate Change:");
        a1.display();
        a2.display();

        BankAccount a3 = new BankAccount(103, 15000);
        a3.display();
    }
}
