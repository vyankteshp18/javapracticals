// Practical 9: Share Market Application using Multithreading and Synchronization
import java.util.Scanner;

// Shared resource
class Company {
    String name;
    int availableShares;

    Company(String name, int availableShares) {
        this.name = name;
        this.availableShares = availableShares;
    }

    // synchronized: only one buyer can buy at a time
    synchronized void buyShares(String buyer, int qty) {
        System.out.println(buyer + " requested " + qty + " shares");
        if (qty <= availableShares) {
            availableShares = availableShares - qty;
            System.out.println(buyer + ": Purchase successful");
        } else {
            System.out.println(buyer + ": Purchase failed (Not enough shares)");
        }
        System.out.println("Remaining shares: " + availableShares);
        System.out.println();
    }
}

// Each buyer is a separate thread
class Buyer extends Thread {
    Company company;
    int qty;

    Buyer(String name, Company company, int qty) {
        super(name);
        this.company = company;
        this.qty = qty;
    }

    public void run() {
        company.buyShares(getName(), qty);
    }
}

public class Practical_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Company Name: ");
        String name = sc.nextLine();
        System.out.print("Available Shares: ");
        int shares = sc.nextInt();

        Company c = new Company(name, shares);

        System.out.print("Enter number of buyers: ");
        int n = sc.nextInt();

        Buyer[] buyers = new Buyer[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Buyer " + (i + 1) + " wants: ");
            int q = sc.nextInt();
            buyers[i] = new Buyer("Buyer " + (i + 1), c, q);
        }

        System.out.println();
        System.out.println("===== SHARE MARKET APPLICATION =====");
        System.out.println();

        for (int i = 0; i < n; i++) {
            buyers[i].start();
        }

        sc.close();
    }
}
