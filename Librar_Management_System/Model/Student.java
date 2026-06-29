package Model;
import Enum.Role;

import java.util.ArrayList;

public class Student extends User{
    static int count=1;
     private int maxBook = 5;
    ArrayList<Book> booksBorrowed ;
    public Student(String name,String password, Role role) {
        super(count++, name, password, Role.STUDENT);
        booksBorrowed = new ArrayList<>();
    }

    @Override
    public void display() {
        System.out.println("Student ID: " + this.getUserId());
        System.out.println("Student Name: " + this.getName());
    }
    public void addBorrowedBook(Book book) {
        booksBorrowed.add(book);
    }
    public void removeBorrowedBook(Book book) {
        booksBorrowed.remove(book);
    }
    public Book getBorrowedBook(int id) {
        for(Book book : booksBorrowed) {
            if(book.getBookId() == id){
                return book;
            }
        }
        return null;
    }
    public boolean canBorrow(){
        if(booksBorrowed.size()<maxBook){
            return true;
        }
        return false;
    }
    public int getMaxBook() {
        return maxBook;
    }
}