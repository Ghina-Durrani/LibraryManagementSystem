import Enum.Role;
import Model.Admin;
import Model.User;
import Service.*;
import java.util.*;


public class Main {

    static Scanner sc = new Scanner(System.in);

    static UserService           userService    = new UserService();
    static BookService           bookService    = new BookService();
    static TransactionService    txnService     = new TransactionService(userService,bookService);
    static IssueRequestService   requestService = new IssueRequestService(userService, bookService, txnService);
    static AuthService           authService    = new AuthService(userService);
    static FileService           fileService    = new FileService();

    public static void main(String[] args) {

        loadAllData();

        System.out.println("==========================================");
        System.out.println("   WELCOME TO LIBRARY MANAGEMENT SYSTEM  ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            System.out.println("\n1. Login as Admin");
            System.out.println("2. Login as Student");
            System.out.println("3. Exit");
            System.out.print("Select option: ");

            int choice = readInt();
            switch (choice) {
                case 1 -> adminLogin();
                case 2 -> studentLogin();
                case 3 -> {
                    saveAllData();
                    System.out.println("Data saved. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please select 1, 2, or 3.");
            }
        }
        sc.close();
    }

    //Login flows

    static void adminLogin() {
        System.out.println("\n--- Admin Login ---");
        System.out.print("Admin Name : ");
        String name = sc.nextLine().trim();
        System.out.print("Password   : ");
        String password = sc.nextLine().trim();

        Admin admin = authService.adminLogin(name, password);
        if (admin != null) {
            adminDashboard(admin);
        }
    }

    static void studentLogin() {
        System.out.println("\n--- Student Login ---");
        System.out.print("Student ID : ");
        int id = readInt();
        System.out.print("Password   : ");
        String password = sc.nextLine().trim();

        User user = authService.studentLogin(id, password);
        if (user != null) {
            studentDashboard(user);
        }
    }

    //Admin dashboard

    static void adminDashboard(Admin admin) {
        System.out.println("\n==========================================");
        System.out.println("   WELCOME, " + admin.getName().toUpperCase());
        System.out.println("==========================================");

        boolean active = true;
        while (active) {
            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println("--- User Management ---");
            System.out.println(" 1. Register Student");
            System.out.println(" 2. Delete Student");
            System.out.println(" 3. Update Student");
            System.out.println(" 4. Search Student by ID");
            System.out.println(" 5. Search Student by Name");
            System.out.println(" 6. View All Students");
            System.out.println("--- Book Management ---");
            System.out.println(" 7. Add Book");
            System.out.println(" 8. Delete Book");
            System.out.println(" 9. Update Book");
            System.out.println("10. Search Book by ID");
            System.out.println("11. Search Book by Title");
            System.out.println("12. Search Book by Author");
            System.out.println("13. View All Books");
            System.out.println("--- Requests & Transactions ---");
            System.out.println("14. View Pending Requests");
            System.out.println("15. Approve Request");
            System.out.println("16. Reject Request");
            System.out.println("17. Issue Book Directly");
            System.out.println("18. Return Book");
            System.out.println("19. View All Transactions");
            System.out.println("-------------------------------------");
            System.out.println(" 0. Logout");
            System.out.print("Select option: ");

            int choice = readInt();
            switch (choice) {

                case 1 -> {
                    System.out.print("Name     : ");
                    String name = sc.nextLine().trim();
                    System.out.print("Password : ");
                    String pass = sc.nextLine().trim();
                    userService.registerStudent(name, pass);
                }

                case 2 -> {
                    System.out.print("Student ID to delete: ");
                    userService.deleteUser(readInt());
                }

                case 3 -> {
                    System.out.print("Student ID  : ");
                    int uid = readInt();
                    System.out.print("New Name (Enter to skip)    : ");
                    String name = sc.nextLine().trim();
                    System.out.print("New Password (Enter to skip): ");
                    String pass = sc.nextLine().trim();
                    userService.updateUser(uid,
                            name.isEmpty() ? null : name,
                            pass.isEmpty() ? null : pass);
                }

                case 4 -> {
                    System.out.print("Student ID: ");
                    User u = userService.searchById(readInt());
                    if (u != null) u.display();
                }

                case 5 -> {
                    System.out.print("Name keyword: ");
                    String keyword = sc.nextLine().trim();
                    userService.searchByName(keyword).forEach(User::display);
                }

                case 6 -> userService.viewAllStudents();

                case 7 -> {
                    System.out.print("Title  : ");
                    String title = sc.nextLine().trim();
                    System.out.print("Author : ");
                    String author = sc.nextLine().trim();
                    System.out.print("Total Copies: ");
                    int copies = readInt();
                    bookService.addBook(title, author, copies);
                }

                case 8 -> {
                    System.out.print("Book ID to delete: ");
                    bookService.deleteBook(readInt());
                }

                case 9 -> {
                    System.out.print("Book ID: ");
                    int bid = readInt();
                    System.out.print("New Title (Enter to skip) : ");
                    String title = sc.nextLine().trim();
                    System.out.print("New Author (Enter to skip): ");
                    String author = sc.nextLine().trim();
                    System.out.print("New Total Copies (0 to skip): ");
                    int copies = readInt();
                    bookService.updateBook(bid,
                            title.isEmpty() ? null : title,
                            author.isEmpty() ? null : author,
                            copies);
                }

                case 10 -> {
                    System.out.print("Book ID: ");
                    var b = bookService.searchById(readInt());
                    if (b != null) b.displayBook();
                }

                case 11 -> {
                    System.out.print("Title keyword: ");
                    bookService.searchByTitle(sc.nextLine().trim()).forEach(b -> b.displayBook());
                }

                case 12 -> {
                    System.out.print("Author keyword: ");
                    bookService.searchByAuthor(sc.nextLine().trim()).forEach(b -> b.displayBook());
                }

                case 13 -> bookService.viewAllBooks();

                case 14 -> requestService.viewPendingRequests();

                case 15 -> {
                    System.out.print("Request ID to approve: ");
                    requestService.approveRequest(sc.nextInt());
                }

                case 16 -> {
                    System.out.print("Request ID to reject: ");
                    requestService.rejectRequest(sc.nextInt());
                }

                case 17 -> {
                    System.out.print("Student ID : ");
                    int sid = readInt();
                    System.out.print("Book ID    : ");
                    int bid = readInt();
                    txnService.issueBook(sid, bid);
                }

                case 18 -> {
                    System.out.print("Student ID : ");
                    int sid = readInt();
                    System.out.print("Book ID    : ");
                    int bid = readInt();
                    txnService.returnBook(sid, bid);
                }

                case 19 -> txnService.displayAllTransactions();

                case 0 -> {
                    System.out.println("Logged out.");
                    active = false;
                }

                default -> System.out.println("Invalid option. Please select 0-19.");
            }
        }
    }

    //Student dashboard

    static void studentDashboard(User user) {
        System.out.println("\n==========================================");
        System.out.println("   WELCOME, " + user.getName().toUpperCase());
        System.out.println("==========================================");

        boolean active = true;
        while (active) {
            System.out.println("\n========== STUDENT DASHBOARD ==========");
            System.out.println("1. Search Book by Title");
            System.out.println("2. Search Book by Author");
            System.out.println("3. View All Available Books");
            System.out.println("4. Request a Book");
            System.out.println("5. View My Requests");
            System.out.println("6. View My Transactions");
            System.out.println("---------------------------------------");
            System.out.println("0. Logout");
            System.out.print("Select option: ");

            int choice = readInt();
            switch (choice) {

                case 1 -> {
                    System.out.print("Title keyword: ");
                    bookService.searchByTitle(sc.nextLine().trim()).forEach(b -> b.displayBook());
                }

                case 2 -> {
                    System.out.print("Author keyword: ");
                    bookService.searchByAuthor(sc.nextLine().trim()).forEach(b -> b.displayBook());
                }

                case 3 -> bookService.viewAvailableBooks();

                case 4 -> {
                    System.out.print("Book ID to request: ");
                    int bid = readInt();
                    requestService.requestBook(user.getUserId(), bid);
                }

                case 5 -> requestService.viewRequestsByStudent(user.getUserId());

                case 6 -> txnService.displayStudentTransactions(user.getUserId());

                case 0 -> {
                    System.out.println("Logged out.");
                    active = false;
                }

                default -> System.out.println("Invalid option. Please select 0-6.");
            }
        }
    }

    // File persistence

    static void saveAllData() {
        System.out.println("Saving data...");
        fileService.saveUsers(userService.getAllUsers());
        fileService.saveBooks(bookService.getAllBooks());
        fileService.saveTransactions(txnService.getAllTransactions());
        fileService.saveRequests(requestService.getAllRequests());
        System.out.println("All data saved successfully.");
    }

    static void loadAllData() {
        System.out.println("Loading saved data...");
        userService.loadUsers(fileService.loadUsers());
        bookService.loadBooks(fileService.loadBooks());
        txnService.loadTransactions(fileService.loadTransactions());
        requestService.loadRequests(fileService.loadRequests());
        System.out.println("Data loaded.\n");
    }

    // Input helper
    static int readInt() {
        try {
            int val = Integer.parseInt(sc.nextLine().trim());
            return val;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }
}
