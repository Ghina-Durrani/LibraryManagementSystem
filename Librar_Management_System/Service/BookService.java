package Service;

import Model.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BookService {

    private HashMap<Integer, Book> books;

    public BookService() {
        books = new HashMap<>();
    }
    // Add
    public Book addBook(String title, String author, int totalCopies) {
        for (Book b : books.values()) {
            if (b.getTitle().equalsIgnoreCase(title) &&
                    b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println("Book '" + title + "' by " + author + " already exists.");
                return null;
            }
        }
        Book book = new Book(title, author, totalCopies);
        books.put(book.getBookId(), book);
        System.out.println("Book added successfully. ID: " + book.getBookId());
        return book;
    }

    //Delete
    public boolean deleteBook(int bookId) {
        if (!books.containsKey(bookId)) {
            System.out.println("Delete failed: Book ID " + bookId + " not found.");
            return false;
        }
        Book removed = books.remove(bookId);
        System.out.println("Book deleted: " + removed.getTitle());
        return true;
    }

    // Update
    public boolean updateBook(int bookId, String newTitle, String newAuthor, int newTotalCopies) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("Update failed: Book ID " + bookId + " not found.");
            return false;
        }
        if (newTitle != null && !newTitle.isBlank()) {
            book.setTitle(newTitle);
        }
        if (newAuthor != null && !newAuthor.isBlank()) {
            book.setAuthor(newAuthor);
        }
        if (newTotalCopies > 0) {
            int diff = newTotalCopies - book.getTotalCopies();
            book.setTotalCopies(newTotalCopies);
            int newAvailable = book.getAvailableCopies() + diff;
            book.setAvailableCopies(Math.max(0, newAvailable));
        }
        System.out.println("Book updated successfully.");
        return true;
    }

    // Search
    public Book searchById(int bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            System.out.println("No book found with ID: " + bookId);
        }
        return book;
    }
    public List<Book> searchByTitle(String keyword) {
        List<Book> result = new ArrayList<>();
        for(Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        if(result.isEmpty()) {
            System.out.println("No books found with title: " + keyword);
        }
        return result;
    }
    public List<Book> searchByAuthor(String keyword) {
        List<Book> result = new ArrayList<>();
        for(Book b : books.values()) {
            if (b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        if(result.isEmpty()) {
            System.out.println("No books found by author: " + keyword);
        }
        return result;
    }

    // View
    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("===== ALL BOOKS =====");
        for (Book b : books.values()) {
            b.displayBook();
            System.out.println("Available: " + b.getAvailableCopies() + "/" + b.getTotalCopies());
            System.out.println("---------------------");
        }
    }

    public void viewAvailableBooks() {
        boolean found = false;
        System.out.println("===== AVAILABLE BOOKS =====");
        for (Book b : books.values()) {
            if (b.isAvailableCopies()) {
                b.displayBook();
                System.out.println("Available: " + b.getAvailableCopies() + "/" + b.getTotalCopies());
                System.out.println("---------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No books currently available.");
    }
    //Used by TransactionService
    public Book getBook(int bookId) {
        return books.get(bookId);
    }

    public HashMap<Integer, Book> getAllBooks() {
        return books;
    }

    public void loadBooks(HashMap<Integer, Book> integerBookHashMap) {
        this.books = integerBookHashMap;
    }
}