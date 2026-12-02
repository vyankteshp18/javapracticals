// Practical 4: ATM Machine Simulation with Custom Exception
import java.util.Scanner;

// Custom checked exception
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Account class (Encapsulation)
class Account {
    private double balance;          // private data member
    static int userCount;            // static data member

    // static block
    static {
        userCount = 0;
        System.out.println("ATM Machine Started");
    }

    Account(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            // unchecked exception
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance = balance + amount;
        System.out.println("Amount deposited successfully.");
        System.out.println("Balance = " + balance);
    }

    void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            // checked (custom) exception
            throw new InsufficientBalanceException("Insufficient Balance! Available = " + balance);
        }
        balance = balance - amount;
        System.out.println("Please collect your cash.");
        System.out.println("Balance = " + balance);
    }

    double getBalance() {
        return balance;
    }

    // static method
    static void showUserCount() {
        System.out.println("Total ATM Users: " + userCount);
    }
}

public class Practical_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account(10000);
        Account.userCount++;

        int choice;
        do {
            System.out.println();
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Inquiry");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double d = sc.nextDouble();
                    try {
                        acc.deposit(d);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    try {
                        acc.withdraw(w);
                    } catch (InsufficientBalanceException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Current Balance = " + acc.getBalance());
                    break;
                case 4:
                    Account.showUserCount();
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
