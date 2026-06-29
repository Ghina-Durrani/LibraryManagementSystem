package Service;

import Model.Admin;
import Model.User;
import Enum.Role;

public class AuthService {

    private UserService userService;
    private Admin admin;

    public AuthService(UserService userService) {
        this.userService = userService;
        this.admin = new Admin(9999, "Admin", "admin123", Role.ADMIN);
    }

    // Admin Login
    public Admin adminLogin(String adminName, String password) {
        if (admin.getName().equals(adminName) && admin.getPassword().equals(password)) {
            System.out.println("Admin login successful. Welcome, " + admin.getName());
            return admin;
        }
        System.out.println("Admin login failed: Invalid credentials.");
        return null;
    }

    // Student Login
    public User studentLogin(int userId, String password) {
        User user = userService.searchById(userId);
        if (user == null) {
            System.out.println("Login failed: Student ID " + userId + " not found.");
            return null;
        }
        if (!user.getPassword().equals(password)) {
            System.out.println("Login failed: Incorrect password.");
            return null;
        }
        System.out.println("Student login successful. Welcome, " + user.getName());
        return user;
    }
    public Admin getAdmin() {
        return admin;
    }
}
