//2.Bank Account Upgrade
class BankAccount {
    long accountNumber;
    String holderName;
    double balance;

    BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    
    SavingsAccount(BankAccount b, double interestRate, double minimumBalance) {
        super(b.accountNumber, b.holderName, b.balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest credited: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccountUpgrade {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(12345, "Amirtha", 10000);

        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Account Details:");
        s1.display();

        System.out.println("\nWithdrawal 1:");
        s1.withdraw(3000);

        System.out.println("Balance: " + s1.balance);

        System.out.println("\nWithdrawal 2:");
        s1.withdraw(6000);

        System.out.println("Balance: " + s1.balance);

        System.out.println("\nAfter Interest:");
        s1.creditInterest();

        System.out.println("Final Balance: " + s1.balance);
    }
}
