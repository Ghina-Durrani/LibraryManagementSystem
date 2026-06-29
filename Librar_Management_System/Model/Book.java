package Model;
import Enum.Role;

import java.io.Serializable;

public class Book implements Serializable {
    private static int count=1;
    private int bookId;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;
    public Book(String title, String author, int totalCopies){
        this.title = title;
        this.bookId = count++;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }
   public void decrementAvailableCopies(){
        if(availableCopies>0){
            availableCopies--;
        }else{
            System.out.println("No available copies");
        }
    }
    public void incrementAvailableCopies(){
        if(availableCopies<totalCopies){
            availableCopies++;
        }else{
            System.out.println("Available copies > total copies");
        }
    }
    public boolean isAvailableCopies(){
        return availableCopies>0;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }
    public void displayBook(){
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}
