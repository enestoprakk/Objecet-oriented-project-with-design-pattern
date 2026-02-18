package gui;

import model.User;
import model.Voyage;
import service.VoyageList;
import command.factory.VoyageFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class AdminPanelFrame extends JFrame {
    private final User admin;
    private final VoyageList voyageList;
    private final DefaultListModel<String> voyageModel = new DefaultListModel<>();
    private final JList<String> voyageJList = new JList<>(voyageModel);

    public AdminPanelFrame(User admin, VoyageList voyageList) {
        this.admin = admin;
        this.voyageList = voyageList;

        setTitle("Admin Panel - " + admin.getName());
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(Color.WHITE);

        // Liste başlığı
        JLabel titleLabel = new JLabel("🗺️ Voyage Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 5, 0));

        // Liste ayarları
        voyageJList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(voyageJList);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Butonlar
        JButton btnAdd = new JButton("Add Voyage");
        JButton btnRemove = new JButton("Remove Voyage");

        btnAdd.setBackground(new Color(76, 175, 80));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAdd.setFocusPainted(false);

        btnRemove.setBackground(new Color(244, 67, 54));
        btnRemove.setForeground(Color.WHITE);
        btnRemove.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRemove.setFocusPainted(false);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnRemove);

        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshVoyageList();

        // Buton işlevleri
        btnAdd.addActionListener((ActionEvent e) -> showAddDialog());
        btnRemove.addActionListener((ActionEvent e) -> {
            int index = voyageJList.getSelectedIndex();
            if (index >= 0) {
                voyageList.getVoyages().remove(index);
                refreshVoyageList();
            } else {
                JOptionPane.showMessageDialog(this, "Please select a voyage to remove.");
            }
        });
    }

    private void refreshVoyageList() {
        voyageModel.clear();
        for (Voyage v : voyageList.getVoyages()) {
            voyageModel.addElement(v.getSummary());
        }
    }

    private void showAddDialog() {
        JTextField typeField = new JTextField();
        JTextField fromField = new JTextField();
        JTextField toField = new JTextField();
        JTextField dateField = new JTextField("2025-06-20T10:00"); // ISO format örneği

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panel.add(new JLabel("Type (bus/plane):"));
        panel.add(typeField);
        panel.add(new JLabel("From:"));
        panel.add(fromField);
        panel.add(new JLabel("To:"));
        panel.add(toField);
        panel.add(new JLabel("Departure (e.g., 2025-06-20T10:00):"));
        panel.add(dateField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add Voyage", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String type = typeField.getText().trim().toLowerCase();
                String from = fromField.getText().trim();
                String to = toField.getText().trim();
                LocalDateTime time = LocalDateTime.parse(dateField.getText().trim());

                Voyage newVoyage = VoyageFactory.createVoyage(type, from, to, time);
                voyageList.addVoyage(newVoyage);
                refreshVoyageList();
                JOptionPane.showMessageDialog(this, "Voyage added successfully.");
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }
}
