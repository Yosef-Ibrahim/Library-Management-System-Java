import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;


    public Library() {
        books = new ArrayList<>();
    }


    public void addBook(Book newBook) {
        for (Book b : books) {
            if (b.getId() == newBook.getId()) {
                System.out.println("\n❌ Error: Cannot add book! A book with ID " + newBook.getId() + " already exists.");
                return;
            }
        }

        books.add(newBook);
        System.out.println("\n✅ Book added successfully: " + newBook.getTitle());
    }

    public void displayAvailableBooks() {
        System.out.println("--- Available Books ---");
        boolean found = false;


        for (Book b : books) {

            if (!b.isBorrowed()) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books right now.");
        }
    }
    public void borrowBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (!b.isBorrowed()) {
                    b.setBorrowed(true);
                    System.out.println("Book borrowed successfully: " + b.getTitle());
                } else {
                    System.out.println("Sorry, this book is currently borrowed.");
                }
                return;
            }
        }
        System.out.println("No book found with this ID.");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                if (b.isBorrowed()) {
                    b.setBorrowed(false);
                    System.out.println("Book returned successfully: " + b.getTitle());
                } else {
                    System.out.println("This book is already in the library and not borrowed!");
                }
                return;
            }
        }
        System.out.println("No book found with this ID.");
    }
}