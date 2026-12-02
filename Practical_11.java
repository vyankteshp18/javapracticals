// Practical 11: File I/O Operations
import java.io.*;
import java.util.Scanner;

public class Practical_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File("student.txt");
        int choice;

        do {
            System.out.println("===== FILE I/O OPERATIONS =====");
            System.out.println("1. Create File");
            System.out.println("2. Write File");
            System.out.println("3. Read File");
            System.out.println("4. Append File");
            System.out.println("5. File Information");
            System.out.println("6. Delete File");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        if (file.createNewFile()) {
                            System.out.println("File created successfully.");
                        } else {
                            System.out.println("File already exists.");
                        }
                        break;

                    case 2:
                        System.out.print("Enter data to write: ");
                        String data = sc.nextLine();
                        FileWriter fw = new FileWriter(file);       // overwrite mode
                        fw.write(data);
                        fw.close();
                        System.out.println("Data written successfully.");
                        break;

                    case 3:
                        BufferedReader br = new BufferedReader(new FileReader(file));
                        String line;
                        System.out.println("File Contents:");
                        while ((line = br.readLine()) != null) {
                            System.out.println(line);
                        }
                        br.close();
                        break;

                    case 4:
                        System.out.print("Enter data to append: ");
                        String more = sc.nextLine();
                        FileWriter fa = new FileWriter(file, true); // append mode
                        fa.write("\n" + more);
                        fa.close();
                        System.out.println("Data appended successfully.");
                        break;

                    case 5:
                        if (file.exists()) {
                            System.out.println("File Name: " + file.getName());
                            System.out.println("File Size: " + file.length() + " bytes");
                            System.out.println("File Path: " + file.getAbsolutePath());
                            System.out.println("Read Permission: " + file.canRead());
                            System.out.println("Write Permission: " + file.canWrite());
                        } else {
                            System.out.println("File does not exist.");
                        }
                        break;

                    case 6:
                        if (file.delete()) {
                            System.out.println("File deleted successfully.");
                        } else {
                            System.out.println("File not found.");
                        }
                        break;

                    case 7:
                        System.out.println("Program exited.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (FileNotFoundException e) {
                System.out.println("File not found. Create it first.");
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();

        } while (choice != 7);

        sc.close();
    }
}
