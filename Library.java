import java.util.ArrayList;
import java.util.List;

/**
 * Library class for managing books and members
 */
public class Library {
    private List<Book> books;
    private List<Member> members;

    // Constructor
    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // Getter for books
    public List<Book> getBooks() {
        return books;
    }

    // Getter for members
    public List<Member> getMembers() {
        return members;
    }

    // Method to add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully: " + book.getTitle());
    }

    // Method to add a member
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member added successfully: " + member.getName());
    }

    // Method to find a book by ID
    public Book findBookById(String bookId) {
        for (Book book : books) {
            if (book.getBookId().equals(bookId)) {
                return book;
            }
        }
        return null;
    }

    // Method to find a member by ID
    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    // Method to borrow a book
    public boolean borrowBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null) {
            System.out.println("Error: Member not found!");
            return false;
        }

        if (book == null) {
            System.out.println("Error: Book not found!");
            return false;
        }

        if (book.isBorrowed()) {
            System.out.println("Error: Book is already borrowed!");
            return false;
        }

        book.setBorrowed(true);
        member.borrowBook(book);
        System.out.println("Book borrowed successfully!");
        return true;
    }

    // Method to return a book
    public boolean returnBook(String memberId, String bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null) {
            System.out.println("Error: Member not found!");
            return false;
        }

        if (book == null) {
            System.out.println("Error: Book not found!");
            return false;
        }

        if (!book.isBorrowed()) {
            System.out.println("Error: Book is not currently borrowed!");
            return false;
        }

        boolean returned = member.returnBook(bookId);
        if (returned) {
            book.setBorrowed(false);
            System.out.println("Book returned successfully!");
            return true;
        }

        System.out.println("Error: Member did not borrow this book!");
        return false;
    }

    // Method to view all books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library!");
            return;
        }

        System.out.println("\n========== LIBRARY BOOKS ==========");
        for (Book book : books) {
            book.displayBook();
            System.out.println("-----------------------------------");
        }
    }

    // Method to view all members
    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members in the library!");
            return;
        }

        System.out.println("\n========== LIBRARY MEMBERS ==========");
        for (Member member : members) {
            member.displayMember();
            System.out.println("-----------------------------------");
        }
    }

    // Method to view available books
    public void viewAvailableBooks() {
        System.out.println("\n========== AVAILABLE BOOKS ==========");
        boolean found = false;
        for (Book book : books) {
            if (!book.isBorrowed()) {
                book.displayBook();
                System.out.println("-----------------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available books!");
        }
    }
}
