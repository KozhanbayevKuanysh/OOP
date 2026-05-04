package users;

import enums.Language;
import java.io.Serializable;
import java.util.List;

public class Admin extends User implements Serializable {

    public Admin(String id, String firstName, String lastName, String email, 
                 String password, Language language) {
        super(id, firstName, lastName, email, password, language);
    }

    public void addUser(List<User> users, User user) {
        if (user != null && !users.contains(user)) {
            users.add(user);
            System.out.println(user.getFullName() + " added successfully.");
        }
    }

    public void removeUser(List<User> users, String userId) {
        boolean removed = users.removeIf(u -> u.getId().equals(userId));
        if (removed) {
            System.out.println("User with ID " + userId + " removed.");
        }
    }

    public void updateUser(List<User> users, User updatedUser) {
        removeUser(users, updatedUser.getId());
        addUser(users, updatedUser);
    }

    public void showAllUsers(List<User> users) {
        System.out.println("All Users");
        users.forEach(System.out::println);
    }

    @Override
    public String toString() {
        return super.toString() + " (Admin)";
    }
}