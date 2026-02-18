// UserManager.java (auto-generated placeholder)
package service;

import command.factory.UserFactory;
import model.User;

import java.util.HashMap;
import java.util.Map;

public class UserManager {
    private final Map<String, User> usersByEmail = new HashMap<>();

    public void registerUser(User user) {
        if (usersByEmail.containsKey(user.getEmail())) {
            throw new IllegalArgumentException("Email already registered.");
        }
        usersByEmail.put(user.getEmail(), user);
    }

    public User loginUser(String email, String password) {
        User user = usersByEmail.get(email);
        if (user != null && user.checkPassword(password)) {
            return user;
        }
        return null;
    }

    public void initSampleUsers() {
        registerUser(UserFactory.createUser("Ali", "ali@mail.com", "1234", false));
        registerUser(UserFactory.createUser("Ayşe", "ayse@mail.com", "1234", false));
        registerUser(UserFactory.createUser("Admin", "admin@mail.com", "admin", true));
    }
}
