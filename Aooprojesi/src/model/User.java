package model;

import java.util.UUID;

public class User {
    private final String id;
    private String name;
    private String email;
    private String password;
    private boolean isAdmin;

    public User(String id, String name, String email, String password, boolean isAdmin) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.password = password;
        this.isAdmin = isAdmin;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public boolean isAdmin() { return isAdmin; }
    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
    @Override
    public String toString() {
        return name + " (" + (isAdmin ? "Admin" : "User") + ")";
    }
}