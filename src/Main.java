import java.util.InputMismatchException; // ضفنا دي عشان نمسك الإيرور
import java.util.Scanner;

public class Main {
    public static final String RESET = "\033[0m";
    public static final String CYAN = "\033[0;36m";
    public static final String YELLOW = "\033[0;33m";
    public static final String GREEN = "\033[0;32m";
    public static final String RED = "\033[0;31m";
    public static final String PURPLE = "\033[0;35m";
    public static final String BLUE = "\033[0;34m";

    public static void main(String[] args) {
        Library myLibrary = new Library();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println(CYAN + "======================================================" + RESET);
        System.out.println(CYAN + "   📚 WELCOME TO THE LIBRARY MANAGEMENT SYSTEM 📚   " + RESET);
        System.out.println(CYAN + "======================================================" + RESET);

        while (running) {
            System.out.println(PURPLE + "\n╔════════════════════════════════════════╗" + RESET);
            System.out.println(PURPLE + "║" + YELLOW + "              MAIN MENU                 " + PURPLE + "║" + RESET);
            System.out.println(PURPLE + "╠════════════════════════════════════════╣" + RESET);
            System.out.println(PURPLE + "║ " + GREEN + " [1] ➕ Add a New Book                 " + PURPLE + "║" + RESET);
            System.out.println(PURPLE + "║ " + BLUE + " [2] 📖 Display Available Books        " + PURPLE + "║" + RESET);
            System.out.println(PURPLE + "║ " + YELLOW + " [3] 🤝 Borrow a Book                  " + PURPLE + "║" + RESET);
            System.out.println(PURPLE + "║ " + CYAN + " [4] ↩️  Return a Book                 " + PURPLE + "║" + RESET);
            System.out.println(PURPLE + "║ " + RED + " [5] ❌ Exit                           " + PURPLE + "║" + RESET);
            System.out.println(PURPLE + "╚════════════════════════════════════════╝" + RESET);

            System.out.print(YELLOW + "👉 Enter your choice (1-5): " + RESET);

            // بداية الحماية: هنقول للبرنامج "حاول" تنفذ الكود ده
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // تنظيف الـ Enter

                System.out.println();

                switch (choice) {
                    case 1:
                        System.out.println(GREEN + "--- Add New Book ---" + RESET);
                        System.out.print("Enter Book ID (Numbers only): ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter Book Author: ");
                        String author = scanner.nextLine();

                        Book newBook = new Book(id, title, author, false);
                        myLibrary.addBook(newBook);
                        break;
                    case 2:
                        System.out.println(BLUE + "--- Available Books in Library ---" + RESET);
                        myLibrary.displayAvailableBooks();
                        break;
                    case 3:
                        System.out.println(YELLOW + "--- Borrow a Book ---" + RESET);
                        System.out.print("Enter Book ID to borrow (Numbers only): ");
                        int borrowId = scanner.nextInt();
                        myLibrary.borrowBook(borrowId);
                        break;
                    case 4:
                        System.out.println(CYAN + "--- Return a Book ---" + RESET);
                        System.out.print("Enter Book ID to return (Numbers only): ");
                        int returnId = scanner.nextInt();
                        myLibrary.returnBook(returnId);
                        break;
                    case 5:
                        running = false;
                        System.out.println(RED + "Closing system... Thank you for using our Library! 👋" + RESET);
                        break;
                    default:
                        System.out.println(RED + "⚠️ Invalid choice! Please enter a number between 1 and 5." + RESET);
                }
            }
            catch (InputMismatchException e) {
                System.out.println(RED + "\n⚠️ ERROR: Invalid input! Please enter NUMBERS only, no letters or symbols." + RESET);
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}