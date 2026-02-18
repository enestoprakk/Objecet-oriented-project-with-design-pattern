
package command.factory;

import model.User;

import java.util.UUID;

public class UserFactory {
    public static User createUser(String name, String email, String password, boolean isAdmin) {
        return new User(UUID.randomUUID().toString(), name, email, password, isAdmin);
    }
}