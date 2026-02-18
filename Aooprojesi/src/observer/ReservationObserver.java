package observer;

import model.Reservation;

public interface ReservationObserver {
    void update(Reservation reservation);
}