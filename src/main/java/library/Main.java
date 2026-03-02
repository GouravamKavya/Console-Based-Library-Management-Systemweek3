package library;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Books");
            System.out.println("4. Register Member");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Statistics");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Year: ");
                    int year;

                    try {
                        year = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid year!");
                        break;
                    }

                    Book book = new Book(isbn, title, author, year);
                    library.addBook(book);
                    break;

                case 2:
                    library.displayAllBooks();
                    break;

                case 3:
                    System.out.print("Enter keyword: ");
                    String keyword = scanner.nextLine();
                    List<Book> results = library.searchBooks(keyword);

                    if (results.isEmpty()) {
                        System.out.println("No books found.");
                    } else {
                        for (Book b : results) {
                            System.out.println(b);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    String memberId = scanner.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = scanner.nextLine();

                    Member member = new Member(memberId, name);
                    library.registerMember(member);
                    break;

                case 5:
                    System.out.print("Enter ISBN: ");
                    String borrowIsbn = scanner.nextLine();

                    System.out.print("Enter Member ID: ");
                    String borrowMember = scanner.nextLine();

                    library.borrowBook(borrowIsbn, borrowMember);
                    break;

                case 6:
                    System.out.print("Enter ISBN: ");
                    String returnIsbn = scanner.nextLine();

                    System.out.print("Enter Member ID: ");
                    String returnMember = scanner.nextLine();

                    library.returnBook(returnIsbn, returnMember);
                    break;

                case 7:
                    library.displayStatistics();
                    break;

                case 8:
                    System.out.println("Exiting... Thank you!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}