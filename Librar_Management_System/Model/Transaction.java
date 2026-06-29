package Model;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import Enum.Status;
public class Transaction implements Serializable {
    private static int count=1;
    private static final int    LOAN_DAYS    = 14;
    private static final double FINE_PER_DAY = 2.0;
    private int id;
    private Student student;
    private Book book;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Status status;
    private double fine;

    public Transaction(Student student, Book book, LocalDate issueDate) {
        this.id = (count++);
        this.student = student;
        this.book = book;
        this.issueDate = LocalDate.now();
        this.dueDate = issueDate.plusDays(LOAN_DAYS);
        this.returnDate = null;
        fine = 0.0;
        status = Status.BORROWED;
    }
    public double calculateFine() {
        LocalDate compareDate = (returnDate != null) ? returnDate : LocalDate.now();
        if (compareDate.isAfter(dueDate)) {
            long overdueDays = ChronoUnit.DAYS.between(dueDate, compareDate);
            this.fine = overdueDays * FINE_PER_DAY;
        } else {
            this.fine = 0.0;
        }
        return this.fine;
    }

    public void refreshStatus() {
        if (status == Status.BORROWED && LocalDate.now().isAfter(dueDate)) {
            this.status = Status.OVERDUE;
        }
    }
    public void display(){
        System.out.println("===================================");
        System.out.println("Transaction ID: " + this.id);
        System.out.println("Student Name: " + this.student.getName());
        System.out.println("Book Title: " + this.book.getTitle());
        System.out.println("Issue Date: " + this.issueDate);
        System.out.println("Due Date: " + this.dueDate);
        refreshStatus();
        calculateFine();
        System.out.println("Status: " + this.status);
        if (this.returnDate != null) {
            System.out.println("Return Date: " + this.returnDate);
            System.out.println("Fine: " + this.fine);
        }
        System.out.println("===================================");
    }
    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
