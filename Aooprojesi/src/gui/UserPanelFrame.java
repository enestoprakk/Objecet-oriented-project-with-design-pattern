package gui;

import model.Reservation;
import model.Seat;
import model.User;
import model.Voyage;
import service.ReservationManager;
import service.VoyageList;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.stream.Collectors;

public class UserPanelFrame extends JFrame {
    private final User user;
    private final VoyageList voyageList;
    private final ReservationManager reservationManager;
    private final DefaultListModel<String> busModel = new DefaultListModel<>();
    private final DefaultListModel<String> planeModel = new DefaultListModel<>();
    private final JList<String> busList = new JList<>(busModel);
    private final JList<String> planeList = new JList<>(planeModel);

    public UserPanelFrame(User user, VoyageList voyageList, ReservationManager reservationManager) {
        this.user = user;
        this.voyageList = voyageList;
        this.reservationManager = reservationManager;

        setTitle("Welcome, " + user.getName());
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        mainPanel.setBackground(Color.WHITE);

        JLabel busLabel = new JLabel("🚌 Bus Voyages");
        JLabel planeLabel = new JLabel("✈️ Plane Voyages");
        busLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        planeLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));

        busList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        planeList.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JScrollPane busScroll = new JScrollPane(busList);
        JScrollPane planeScroll = new JScrollPane(planeList);
        busScroll.setPreferredSize(new Dimension(400, 200));
        planeScroll.setPreferredSize(new Dimension(400, 200));

        JButton btnReserve = new JButton("Make Reservation");
        JButton btnMyRes = new JButton("My Reservations");
        JButton btnCancel = new JButton("Cancel Reservation");

        btnReserve.setBackground(new Color(33, 150, 243));
        btnReserve.setForeground(Color.WHITE);
        btnReserve.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnReserve.setFocusPainted(false);

        btnMyRes.setBackground(new Color(76, 175, 80));
        btnMyRes.setForeground(Color.WHITE);
        btnMyRes.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnMyRes.setFocusPainted(false);

        btnCancel.setBackground(new Color(244, 67, 54));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCancel.setFocusPainted(false);

        JPanel listPanel = new JPanel(new GridLayout(2, 2, 15, 10));
        listPanel.setBackground(Color.WHITE);
        listPanel.add(busLabel);
        listPanel.add(planeLabel);
        listPanel.add(busScroll);
        listPanel.add(planeScroll);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnReserve);
        buttonPanel.add(btnMyRes);
        buttonPanel.add(btnCancel);

        mainPanel.add(listPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        refreshVoyages();

        // Liste seçim senkronizasyonu
        busList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                planeList.clearSelection();
            }
        });

        planeList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                busList.clearSelection();
            }
        });

        // Butonlar
        btnReserve.addActionListener((ActionEvent e) -> handleReservation());
        btnMyRes.addActionListener((ActionEvent e) -> showMyReservations());
        btnCancel.addActionListener((ActionEvent e) -> cancelReservation());
    }

    private void refreshVoyages() {
        busModel.clear();
        planeModel.clear();

        List<Voyage> buses = voyageList.getVoyages().stream()
                .filter(v -> v.getType().equalsIgnoreCase("bus"))
                .collect(Collectors.toList());
        List<Voyage> planes = voyageList.getVoyages().stream()
                .filter(v -> v.getType().equalsIgnoreCase("plane"))
                .collect(Collectors.toList());

        for (Voyage v : buses) busModel.addElement(v.getSummary());
        for (Voyage v : planes) planeModel.addElement(v.getSummary());
    }

    private void handleReservation() {
        Voyage selectedVoyage = null;

        if (!busList.isSelectionEmpty()) {
            int index = busList.getSelectedIndex();
            selectedVoyage = voyageList.getVoyages().stream()
                    .filter(v -> v.getType().equalsIgnoreCase("bus"))
                    .collect(Collectors.toList()).get(index);
        } else if (!planeList.isSelectionEmpty()) {
            int index = planeList.getSelectedIndex();
            selectedVoyage = voyageList.getVoyages().stream()
                    .filter(v -> v.getType().equalsIgnoreCase("plane"))
                    .collect(Collectors.toList()).get(index);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a voyage.");
            return;
        }

        showSeatSelection(selectedVoyage);
    }

    private void showSeatSelection(Voyage voyage) {
        JPanel seatPanel;

        if (voyage.getType().equalsIgnoreCase("bus")) {
            seatPanel = buildBusSeatPanel(voyage);
        } else {
            seatPanel = buildPlaneSeatPanel(voyage);
        }

        int option = JOptionPane.showConfirmDialog(this, seatPanel,
                "Select a Seat (" + voyage.getType().toUpperCase() + ")",
                JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            for (Component c : seatPanel.getComponents()) {
                if (c instanceof JToggleButton toggle && toggle.isSelected()) {
                    int seatNo = Integer.parseInt(toggle.getText().trim().replace("X", ""));
                    boolean success = reservationManager.reserveSeat(user, voyage, seatNo);
                    if (success) {
                        JOptionPane.showMessageDialog(this, "Reservation successful!");
                        busList.clearSelection();
                        planeList.clearSelection();
                    }
                    break;
                }
            }
        }
    }

    private JPanel buildBusSeatPanel(Voyage voyage) {
        JPanel panel = new JPanel(new GridLayout(0, 5, 10, 10)); // 2+2 + boşluk
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<Seat> seats = voyage.getSeats();
        for (int i = 0; i < seats.size(); i++) {
            if (i % 4 == 2) panel.add(new JLabel(" "));
            Seat seat = seats.get(i);
            JToggleButton btn = new JToggleButton(formatSeatText(seat));
            btn.setEnabled(!seat.isReserved());
            panel.add(btn);
        }

        return panel;
    }

    private JPanel buildPlaneSeatPanel(Voyage voyage) {
        JPanel panel = new JPanel(new GridLayout(0, 7, 10, 10)); // 3+3 + boşluk
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        List<Seat> seats = voyage.getSeats();
        for (int i = 0; i < seats.size(); i++) {
            if (i % 6 == 3) panel.add(new JLabel(" "));
            Seat seat = seats.get(i);
            JToggleButton btn = new JToggleButton(formatSeatText(seat));
            btn.setEnabled(!seat.isReserved());
            panel.add(btn);
        }

        return panel;
    }

    private String formatSeatText(Seat seat) {
        return seat.isReserved() ? seat.getSeatNumber() + " X" : String.valueOf(seat.getSeatNumber());
    }

    private void showMyReservations() {
        JTextArea area = new JTextArea();
        StringBuilder sb = new StringBuilder();
        for (Reservation r : reservationManager.getAllReservations()) {
            if (r.getUser().equals(user)) {
                sb.append(r).append("\n");
            }
        }
        area.setText(sb.length() > 0 ? sb.toString() : "No reservations.");
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "My Reservations", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cancelReservation() {
        List<Reservation> userReservations = reservationManager.getAllReservations().stream()
                .filter(r -> r.getUser().equals(user))
                .collect(Collectors.toList());

        if (userReservations.isEmpty()) {
            JOptionPane.showMessageDialog(this, "You have no reservations to cancel.");
            return;
        }

        String[] options = userReservations.stream()
                .map(Reservation::toString)
                .toArray(String[]::new);

        String selected = (String) JOptionPane.showInputDialog(this,
                "Select a reservation to cancel:",
                "Cancel Reservation",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                null);

        if (selected != null) {
            Reservation toCancel = userReservations.stream()
                    .filter(r -> r.toString().equals(selected))
                    .findFirst().orElse(null);

            if (toCancel != null) {
                reservationManager.cancelReservation(user,
                        toCancel.getVoyage(),
                        toCancel.getSeat().getSeatNumber());
                JOptionPane.showMessageDialog(this, "Reservation canceled.");
            }
        }
    }
}
