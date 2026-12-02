// Practical 1: Calculator using switch case and do-while loop
import java.util.Scanner;

public class Practical_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        int a, b;

        do {
            System.out.println("--- Calculator ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter first number: ");
                a = sc.nextInt();
                System.out.print("Enter second number: ");
                b = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Result = " + (a + b));
                        break;
                    case 2:
                        System.out.println("Result = " + (a - b));
                        break;
                    case 3:
                        System.out.println("Result = " + (a * b));
                        break;
                    case 4:
                        if (b == 0) {
                            System.out.println("Cannot divide by zero!");
                        } else {
                            System.out.println("Result = " + (a / b));
                        }
                        break;
                }
            } else if (choice == 5) {
                System.out.println("Calculator exited.");
            } else {
                System.out.println("Invalid choice!");
            }
            System.out.println();

        } while (choice != 5);

        sc.close();
    }
}
