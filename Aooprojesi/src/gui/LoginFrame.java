package gui;

import command.factory.UserFactory;
import model.User;
import service.ReservationManager;
import service.UserManager;
import service.VoyageList;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {

    public LoginFrame(UserManager userManager, VoyageList voyageList, ReservationManager reservationManager) {
        setTitle("Online Reservation System");
        setSize(420, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🎨 Ana panel
        JPanel mainPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        mainPanel.setBackground(Color.WHITE);

        // ✏️ Giriş bileşenleri
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        // 🎨 Buton stilleri
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

        loginBtn.setBackground(new Color(33, 150, 243));   // Mavi
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(buttonFont);
        loginBtn.setFocusPainted(false);

        registerBtn.setBackground(new Color(76, 175, 80)); // Yeşil
        registerBtn.setForeground(Color.WHITE);
        registerBtn.setFont(buttonFont);
        registerBtn.setFocusPainted(false);

        // ➕ Bileşenleri panele ekle
        mainPanel.add(emailLabel);
        mainPanel.add(emailField);
        mainPanel.add(passLabel);
        mainPanel.add(passField);
        mainPanel.add(new JLabel()); // boşluk
        mainPanel.add(new JLabel());
        mainPanel.add(loginBtn);
        mainPanel.add(registerBtn);

        // Ekleme
        add(mainPanel);

        // 🎯 Login Action
        loginBtn.addActionListener((ActionEvent e) -> {
            String email = emailField.getText();
            String password = new String(passField.getPassword());
            User user = userManager.loginUser(email, password);
            if (user != null) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose();
                if (user.isAdmin()) {
                    new AdminPanelFrame(user, voyageList).setVisible(true);
                } else {
                    new UserPanelFrame(user, voyageList, reservationManager).setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials.");
            }
        });

        // 🎯 Register Action
        registerBtn.addActionListener((ActionEvent e) -> {
            JTextField nameField = new JTextField();
            JTextField newEmailField = new JTextField();
            JPasswordField newPassField = new JPasswordField();

            JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            panel.add(new JLabel("Name:"));
            panel.add(nameField);
            panel.add(new JLabel("Email:"));
            panel.add(newEmailField);
            panel.add(new JLabel("Password:"));
            panel.add(newPassField);

            int result = JOptionPane.showConfirmDialog(this, panel, "Register",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    String name = nameField.getText();
                    String newEmail = newEmailField.getText();
                    String newPass = new String(newPassField.getPassword());

                    if (name.trim().isEmpty() || newEmail.trim().isEmpty() || newPass.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this, "All fields are required.");
                        return;
                    }

                    User user = UserFactory.createUser(name, newEmail, newPass, false);
                    userManager.registerUser(user);
                    JOptionPane.showMessageDialog(this, "Registration successful!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });
    }
}
