// Practical 7: Electricity Bill Generator using Interface and Exception Handling
import java.util.InputMismatchException;
import java.util.Scanner;

// Custom exception for invalid units
class InvalidUnitException extends Exception {
    public InvalidUnitException(String message) {
        super(message);
    }
}

// Interface for bill calculation
interface Bill {
    int calculateBill(int units);
}

// Domestic: first 100 units @ Rs.2, above 100 @ Rs.3
class DomesticCustomer implements Bill {
    public int calculateBill(int units) {
        if (units <= 100) {
            return units * 2;
        } else {
            return 100 * 2 + (units - 100) * 3;
        }
    }
}

// Commercial: first 100 units @ Rs.6, above 100 @ Rs.9
class CommercialCustomer implements Bill {
    public int calculateBill(int units) {
        if (units <= 100) {
            return units * 6;
        } else {
            return 100 * 6 + (units - 100) * 9;
        }
    }
}

public class Practical_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 2; i++) {
            try {
                System.out.println("1. Domestic Customer");
                System.out.println("2. Commercial Customer");
                System.out.print("Enter customer type: ");
                int type = sc.nextInt();

                Bill b;
                if (type == 1) {
                    b = new DomesticCustomer();
                } else if (type == 2) {
                    b = new CommercialCustomer();
                } else {
                    System.out.println("Invalid customer type!");
                    System.out.println();
                    continue;
                }

                System.out.print("Enter number of units: ");
                int units = sc.nextInt();

                if (units < 0) {
                    throw new InvalidUnitException("Units cannot be negative!");
                }

                System.out.println("Electricity Bill = Rs. " + b.calculateBill(units));

            } catch (InvalidUnitException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter numbers only!");
                sc.nextLine(); // clear wrong input
            }
            System.out.println();
        }

        sc.close();
    }
}
