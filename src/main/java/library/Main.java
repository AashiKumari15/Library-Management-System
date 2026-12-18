package library;

import java.sql.SQLException;
import java.util.*;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    private static String read(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    public static void main(String[] args) {
        BookService service = new BookServiceImpl(new JdbcBookDao());
        while (true) {
            System.out.println("\n1 Add copy   2 List   3 Issue   4 Return   0 Exit");
            try {
                switch (read("Choice > ")) {
                    case "1":
                        service.add(read("Title > "));
                        System.out.println("Added. Choose 2 to see the ID.");
                        break;
                    case "2":
                        List<Book> books = service.list();
                        if (books.isEmpty()) System.out.println("No books yet.");
                        for (Book book : books) {
                            String status = book.getBorrower() == null
                                ? "Available" : "Issued to " + book.getBorrower();
                            System.out.printf("%d | %s | %s%n", book.getId(), book.getTitle(), status);
                        }
                        break;
                    case "3":
                        int id = Integer.parseInt(read("Copy ID > "));
                        boolean issued = service.issue(id, read("Borrower > "));
                        System.out.println(issued ? "Issued." : "Unknown ID or already issued.");
                        break;
                    case "4":
                        boolean returned = service.returnBook(Integer.parseInt(read("Copy ID > ")));
                        System.out.println(returned ? "Returned." : "Unknown ID or already available.");
                        break;
                    case "0": return;
                    default: System.out.println("Choose 0 to 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (NoSuchElementException e) {
                return;
            }
        }
    }
}

