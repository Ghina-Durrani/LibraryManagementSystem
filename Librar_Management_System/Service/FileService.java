package Service;

import Model.Book;
import Model.IssueRequest;
import Model.Transaction;
import Model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FileService {

    private static final String USERS_FILE        = "data/users.ser";
    private static final String BOOKS_FILE        = "data/books.ser";
    private static final String TRANSACTIONS_FILE = "data/transactions.ser";
    private static final String REQUESTS_FILE     = "data/requests.ser";

    public FileService() {
        new File("data").mkdirs();
    }

    //Save

    public void saveUsers(HashMap<Integer, User> users) {
        saveToFile(USERS_FILE, users);
    }

    public void saveBooks(HashMap<Integer, Book> books) {
        saveToFile(BOOKS_FILE, books);
    }

    public void saveTransactions(List<Transaction> transactions) {
        saveToFile(TRANSACTIONS_FILE, new ArrayList<>(transactions));
    }

    public void saveRequests(List<IssueRequest> requests) {
        saveToFile(REQUESTS_FILE, new ArrayList<>(requests));
    }

    //Load

    @SuppressWarnings("unchecked")
    public HashMap<Integer, User> loadUsers() {
        Object data = loadFromFile(USERS_FILE);
        return data != null ? (HashMap<Integer, User>) data : new HashMap<>();
    }

    @SuppressWarnings("unchecked")
    public HashMap<Integer, Book> loadBooks() {
        Object data = loadFromFile(BOOKS_FILE);
        return data != null ? (HashMap<Integer, Book>) data : new HashMap<>();
    }

    @SuppressWarnings("unchecked")
    public List<Transaction> loadTransactions() {
        Object data = loadFromFile(TRANSACTIONS_FILE);
        return data != null ? (List<Transaction>) data : new ArrayList<>();
    }

    @SuppressWarnings("unchecked")
    public List<IssueRequest> loadRequests() {
        Object data = loadFromFile(REQUESTS_FILE);
        return data != null ? (List<IssueRequest>) data : new ArrayList<>();
    }


    private void saveToFile(String path, Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.out.println("Error saving to " + path + ": " + e.getMessage());
        }
    }

    private Object loadFromFile(String path) {
        File file = new File(path);
        if (!file.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + path);
        } catch (IOException e) {
            System.out.println("Error reading " + path + ": " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Data format mismatch in " + path + ": " + e.getMessage());
        }
        return null;
    }
}