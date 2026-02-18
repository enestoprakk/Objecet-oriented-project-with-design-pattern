package observer;

import model.Reservation;

public class EmailNotificationObserver implements ReservationObserver {
    @Override
    public void update(Reservation reservation) {
        // Simülasyon amaçlı e-posta çıktısı
        System.out.println("[EMAIL] Notification sent to: " +
                reservation.getUser().getEmail() +
                " for seat " + reservation.getSeat().getSeatNumber() +
                " on voyage " + reservation.getVoyage().getSummary());
    }
}
