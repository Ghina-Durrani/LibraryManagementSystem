package Model;
import Enum.Role;
public class Admin extends User {
    public Admin(int userId, String name, String password, Role role) {
        super(userId, name,password, Role.ADMIN);
    }

    @Override
    public void display() {
        System.out.println("Admin ID: " + getUserId());
        System.out.println("Admin Name: " + getName());
    }
}
