class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    // Parameterized constructor
    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Withdrawal method
    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

class SavingsAccount extends BankAccount {

    double interestRate;
    double minimumBalance;

    // Parameterized constructor
    SavingsAccount(int accountNumber, String holderName, double balance,
                   double interestRate, double minimumBalance) {

        super(accountNumber, holderName, balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy constructor
    SavingsAccount(BankAccount b, double interestRate, double minimumBalance) {

        super(b.accountNumber, b.holderName, b.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Method overriding
    @Override
    void withdraw(double amount) {

        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful");
        } else {
            System.out.println("Withdrawal rejected: Minimum balance required");
        }
    }

    // Credit interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class Inheritance2 {
    public static void main(String[] args) {

        // Creating an existing bank account
        BankAccount b1 = new BankAccount(101, "Kumar", 10000);

        // Creating a savings account by copying b1
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Initial Account Details:");
        s1.display();

        System.out.println("\nWithdrawal Operations:");

        // Successful withdrawal
        s1.withdraw(5000);

        // Rejected withdrawal
        s1.withdraw(4000);

        // Adding interest
        s1.creditInterest();

        System.out.println("\nFinal Account Details:");
        s1.display();
    }
}