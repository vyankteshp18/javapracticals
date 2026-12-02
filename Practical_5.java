// Practical 5: String operations and Boxing / Unboxing
import java.util.Scanner;

public class Practical_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        // String class methods
        System.out.println("Length = " + s.length());
        System.out.println("Uppercase = " + s.toUpperCase());
        System.out.println("Lowercase = " + s.toLowerCase());
        System.out.println("First Character = " + s.charAt(0));

        // Boxing: primitive int -> Integer object
        int num = 10;
        Integer obj = num;
        System.out.println("Boxing = " + obj);

        // Unboxing: Integer object -> primitive int
        int value = obj;
        System.out.println("Unboxing = " + value);

        sc.close();
    }
}
