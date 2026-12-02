// Practical 3: Matrix Addition and Multiplication using 2D arrays
import java.util.Scanner;

public class Practical_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] sum = new int[r][c];

        System.out.println("Enter elements of first matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        // Addition
        System.out.println("Addition of two matrices:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum[i][j] = a[i][j] + b[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        // Multiplication (possible only for square matrices here)
        if (r == c) {
            int[][] mul = new int[r][c];
            System.out.println("Multiplication of two matrices:");
            for (int i = 0; i < r; i++) {
                for (int j = 0; j < c; j++) {
                    mul[i][j] = 0;
                    for (int k = 0; k < c; k++) {
                        mul[i][j] = mul[i][j] + a[i][k] * b[k][j];
                    }
                    System.out.print(mul[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("Multiplication not possible (rows must equal columns).");
        }

        sc.close();
    }
}
