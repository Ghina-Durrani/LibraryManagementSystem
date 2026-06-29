package Service;

import Model.Book;
import Model.Student;
import Model.Transaction;
import Model.User;
import Enum.Status;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TransactionService {
    private List<Transaction> transactions;
    private UserService userService;
    private BookService bookService;

    public TransactionService(UserService userService, BookService bookService) {
        this.userService = userService;
        this.bookService = bookService;
        this.transactions = new ArrayList<>();
    }

    public void issueBook(int userId, int bookId) {

        User user = userService.searchById(userId);

        if (user == null) {
            System.out.println("User not found");
            return;
        }
        Student student = (Student) user;
        Book book = bookService.searchById(bookId);
        if (book == null) {
            System.out.println("Book not found");
            return;
        }
        if (!student.canBorrow()) {
            System.out.println("Book limit exceeded");
            return;
        }

        if (!book.isAvailableCopies()) {
            System.out.println("Book not available");
            return;
        }
        book.decrementAvailableCopies();

        student.addBorrowedBook(book);
        Transaction transaction = new Transaction(student, book, LocalDate.now());
        transactions.add(transaction);
        System.out.println("Book issued successfully");
    }

    public void returnBook(int userId,int bookId) {

        User user = userService.searchById(userId);
        if (user == null) {
            System.out.println("User not found");
            return;
        }
        Student student = (Student) user;
        Book book = bookService.searchById(bookId);
        if (book == null) {
            System.out.println("Book not found");
            return;
        }
        Book borrowedBook = student.getBorrowedBook(bookId);

        if (borrowedBook == null) {
            System.out.println("Book not borrowed by "+student.getName());
            return;
        }
        student.removeBorrowedBook(book);
        book.incrementAvailableCopies();
        for (Transaction transaction : transactions) {
            if (transaction.getStudent().getUserId() == userId
                    && transaction.getBook().getBookId() == book.getBookId()
                    && transaction.getStatus() == Status.BORROWED) {
                transaction.setStatus(Status.RETURNED);
                transaction.setReturnDate(LocalDate.now());
                break;
            }
        }

        System.out.println("Book returned successfully");
    }

    public void displayAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found");
            return;
        }
        for (Transaction transaction : transactions) {
            transaction.display();
        }
    }
    public void displayStudentTransactions(int studentId) {
        boolean found = false;
        for (Transaction t : transactions) {
            if (t.getStudent().getUserId() == studentId) {
                t.display();
                found = true;
            }
        }
        if (!found) System.out.println("No transactions found for student ID: " + studentId);
    }

    public List<Transaction> getAllTransactions() {
        return transactions;
    }

    public void loadTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
}
