package observer;

import model.Reservation;

public class ConsoleLoggerObserver implements ReservationObserver {
    @Override
    public void update(Reservation reservation) {
        System.out.println("[LOG] New reservation: " + reservation);
    }
}
