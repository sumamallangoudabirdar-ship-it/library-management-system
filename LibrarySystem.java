import java.util.Scanner;

/**
 * LibrarySystem - Main program with menu-driven interface
 */
public class LibrarySystem {
    private Library library;
    private Scanner scanner;

    // Constructor
    public LibrarySystem() {
        this.library = new Library();
        this.scanner = new Scanner(System.in);
    }

    // Main method
    public static void main(String[] args) {
        LibrarySystem system = new LibrarySystem();
        system.runMenu();
    }

    // Method to run the menu
    public void runMenu() {
        int choice;
        do {
            displayMenu();
            choice = getChoice();
            processChoice(choice);
        } while (choice != 9);
    }

    // Method to display the menu
    private void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("       LIBRARY MANAGEMENT SYSTEM       ");
        System.out.println("========================================");
        System.out.println("1. Add Book");
        System.out.println("2. Add Member");
        System.out.println("3. View All Books");
        System.out.println("4. View Available Books");
        System.out.println("5. View All Members");
        System.out.println("6. Borrow Book");
        System.out.println("7. Return Book");
        System.out.println("8. Display Statistics");
        System.out.println("9. Exit");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    // Method to get user choice
    private int getChoice() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return 0;
        }
    }

    // Method to process user choice
    private void processChoice(int choice) {
        switch (choice) {
            case 1:
                addBook();
                break;
            case 2:
                addMember();
                break;
            case 3:
                library.viewBooks();
                break;
            case 4:
                library.viewAvailableBooks();
                break;
            case 5:
                library.viewMembers();
                break;
            case 6:
                borrowBook();
                break;
            case 7:
                returnBook();
                break;
            case 8:
                displayStatistics();
                break;
            case 9:
                System.out.println("Thank you for using Library Management System!");
                System.out.println("Goodbye!");
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }

    // Method to add a book
    private void addBook() {
        System.out.println("\n--- Add Book ---");
        System.out.print("Enter Book ID: ");
        String bookId = scanner.next();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Book Author: ");
        String author = scanner.nextLine();

        Book book = new Book(bookId, title, author);
        library.addBook(book);
    }

    // Method to add a member
    private void addMember() {
        System.out.println("\n--- Add Member ---");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.next();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Member Name: ");
        String name = scanner.nextLine();

        Member member = new Member(memberId, name);
        library.addMember(member);
    }

    // Method to borrow a book
    private void borrowBook() {
        System.out.println("\n--- Borrow Book ---");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.next();

        System.out.print("Enter Book ID: ");
        String bookId = scanner.next();

        library.borrowBook(memberId, bookId);
    }

    // Method to return a book
    private void returnBook() {
        System.out.println("\n--- Return Book ---");
        System.out.print("Enter Member ID: ");
        String memberId = scanner.next();

        System.out.print("Enter Book ID: ");
        String bookId = scanner.next();

        library.returnBook(memberId, bookId);
    }

    // Method to display statistics
    private void displayStatistics() {
        System.out.println("\n========== LIBRARY STATISTICS ==========");
        System.out.println("Total Books: " + library.getBooks().size());
        System.out.println("Total Members: " + library.getMembers().size());

        int borrowedCount = 0;
        for (Book book : library.getBooks()) {
            if (book.isBorrowed()) {
                borrowedCount++;
            }
        }

        System.out.println("Books Available: " + (library.getBooks().size() - borrowedCount));
        System.out.println("Books Borrowed: " + borrowedCount);
        System.out.println("==========================================");
    }
}
