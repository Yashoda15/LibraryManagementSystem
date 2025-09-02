import java.util.*;

class Book {
    String title;
    boolean isAvailable = true;

    Book(String title) {
        this.title = title;
    }
}

class Library {
    List<Book> books = new ArrayList<>();

    void addBook(String title) {
        books.add(new Book(title));
    }

    void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            System.out.println((i + 1) + ". " + b.title + " - " + (b.isAvailable ? "Available" : "Issued"));
        }
    }

    void issueBook(int index) {
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }
        Book book = books.get(index);
        if (book.isAvailable) {
            book.isAvailable = false;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Sorry, book is already issued.");
        }
    }

    void returnBook(int index) {
        if (index < 0 || index >= books.size()) {
            System.out.println("Invalid book number.");
            return;
        }
        Book book = books.get(index);
        if (!book.isAvailable) {
            book.isAvailable = true;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("This book was not issued.");
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        // Pre-load some books
        lib.addBook("C Programming");
        lib.addBook("Java Basics");
        lib.addBook("Python for Data Science");

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> lib.showBooks();
                case 2 -> {
                    lib.showBooks();
                    System.out.print("Enter book number to issue: ");
                    int idx = sc.nextInt() - 1;
                    lib.issueBook(idx);
                }
                case 3 -> {
                    lib.showBooks();
                    System.out.print("Enter book number to return: ");
                    int idx = sc.nextInt() - 1;
                    lib.returnBook(idx);
                }
                case 4 -> {
                    System.out.println("Exiting... Thank you for using the Library System.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}

