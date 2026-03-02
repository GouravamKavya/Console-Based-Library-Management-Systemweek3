package library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String BOOKS_FILE = "data/books.txt";
    private static final String MEMBERS_FILE = "data/members.txt";

    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(BOOKS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    Book book = new Book(
                            parts[0],
                            parts[1],
                            parts[2],
                            Integer.parseInt(parts[3])
                    );
                    book.setAvailable(Boolean.parseBoolean(parts[4]));
                    books.add(book);
                }
            }
        } catch (IOException e) {
            System.out.println("Books file not found. Starting fresh.");
        }

        return books;
    }

    public void saveBooks(List<Book> books) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books) {
                pw.println(b.getIsbn() + "," +
                           b.getTitle() + "," +
                           b.getAuthor() + "," +
                           b.getYear() + "," +
                           b.isAvailable());
            }
        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    public List<Member> loadMembers() {
        return new ArrayList<>();
    }

    public void saveMembers(List<Member> members) {
        // Basic version (optional for now)
    }
}