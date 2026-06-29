package Service;

import Model.Admin;
import Model.Student;
import Model.User;
import Enum.Role;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class UserService {

    private HashMap<Integer, User> users;

    public UserService() {
        users = new HashMap<>();
    }

    //Register
    public Student registerStudent(String name, String password) {
        // Check if name already exists
        for (User u : users.values()) {
            if (u.getName().equalsIgnoreCase(name) && u.getRole() == Role.STUDENT) {
                System.out.println("Student with name '" + name + "' already exists.");
                return null;
            }
        }
        Student student = new Student(name, password, Role.STUDENT);
        users.put(student.getUserId(), student);
        System.out.println("Student registered successfully. ID: " + student.getUserId());
        return student;
    }
    public User login(int userId, String password) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("Login failed: User ID " + userId + " not found.");
            return null;
        }
        if (!user.getPassword().equals(password)) {
            System.out.println("Login failed: Incorrect password.");
            return null;
        }
        System.out.println("Login successful. Welcome, " + user.getName() + " [" + user.getRole() + "]");
        return user;
    }

    // Search
    public User searchById(int userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("No user found with ID: " + userId);
            return null;
        }
        return user;
    }

    public List<User> searchByName(String name) {
        List<User> result = new ArrayList<>();
        for (User u : users.values()) {
            if (u.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(u);
            }
        }
        if (result.isEmpty()) {
            System.out.println("No user found with name: " + name);
        }
        return result;
    }

    // Delete

    public boolean deleteUser(int userId) {
        if (!users.containsKey(userId)) {
            System.out.println("Delete failed: User ID " + userId + " not found.");
            return false;
        }
        User removed = users.remove(userId);
        System.out.println("User deleted: " + removed.getName());
        return true;
    }

    // Update

    public boolean updateUser(int userId, String newName, String newPassword) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("Update failed: User ID " + userId + " not found.");
            return false;
        }
        if (newName != null && !newName.isBlank()) {
            user.setName(newName);
        }
        if (newPassword != null && !newPassword.isBlank()) {
            user.setPassword(newPassword);
        }
        System.out.println("User updated successfully.");
        return true;
    }
    public HashMap<Integer,User> getAllUsers() {
        return users;
    }

    // View

    public void viewAllStudents() {
        boolean found = false;
        System.out.println("===== ALL STUDENTS =====");
        for (User u : users.values()) {
            if (u.getRole() == Role.STUDENT) {
                u.display();
                System.out.println("---------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No students registered.");
    }

    public void loadUsers(HashMap<Integer, User> integerUserHashMap ) {
            this.users = integerUserHashMap;
    }
}
