import com.formdev.flatlaf.FlatLightLaf; // veya FlatDarkLaf
import gui.LoginFrame;
import observer.ConsoleLoggerObserver;
import observer.EmailNotificationObserver;
import service.ReservationManager;
import service.UserManager;
import service.VoyageList;
import command.factory.VoyageFactory;

import javax.swing.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // FlatLaf temasını yükle
        try {
            UIManager.setLookAndFeel(new FlatLightLaf()); // 💡 İstersen FlatDarkLaf() da yazabilirsin
        } catch (Exception e) {
            System.err.println("FlatLaf yüklenemedi: " + e.getMessage());
        }

        // Sistem bileşenlerini oluştur
        UserManager userManager = new UserManager();
        userManager.initSampleUsers();

        VoyageList voyageList = new VoyageList();
        voyageList.addVoyage(VoyageFactory.createVoyage("bus", "Izmir", "Ankara", LocalDateTime.now().plusDays(1)));
        voyageList.addVoyage(VoyageFactory.createVoyage("plane", "Istanbul", "Berlin", LocalDateTime.now().plusDays(2)));

        ReservationManager reservationManager = new ReservationManager();
        reservationManager.addObserver(new ConsoleLoggerObserver());
        reservationManager.addObserver(new EmailNotificationObserver());

        // GUI'yi başlat
        SwingUtilities.invokeLater(() ->
                new LoginFrame(userManager, voyageList, reservationManager).setVisible(true)
        );
    }
}
