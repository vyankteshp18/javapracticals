// Practical 10: Library Management System using ArrayList and HashMap
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Practical_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> books = new HashMap<>();   // Book ID -> "Name - Author"
        ArrayList<Integer> bookIds = new ArrayList<>();      // keeps IDs in added order

        int choice;
        do {
            System.out.println("--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Display Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            int id;
            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    if (books.containsKey(id)) {
                        System.out.println("Book ID already exists");
                        break;
                    }
                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    books.put(id, name + " - " + author);
                    bookIds.add(id);
                    System.out.println("Book Added Successfully");
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    if (books.containsKey(id)) {
                        books.remove(id);
                        bookIds.remove(Integer.valueOf(id));
                        System.out.println("Book Deleted");
                    } else {
                        System.out.println("Book Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    if (books.containsKey(id)) {
                        System.out.println("Book: " + books.get(id));
                    } else {
                        System.out.println("Book Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    if (books.containsKey(id)) {
                        System.out.print("Enter New Book Name: ");
                        String newName = sc.nextLine();
                        System.out.print("Enter New Author: ");
                        String newAuthor = sc.nextLine();
                        books.put(id, newName + " - " + newAuthor);
                        System.out.println("Book Updated Successfully");
                    } else {
                        System.out.println("Book Not Found");
                    }
                    break;

                case 5:
                    if (bookIds.isEmpty()) {
                        System.out.println("No books available");
                    }
                    for (int bid : bookIds) {
                        System.out.println(bid + " : " + books.get(bid));
                    }
                    break;

                case 6:
                    System.out.println("Library Closed");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
            System.out.println();

        } while (choice != 6);

        sc.close();
    }
}
