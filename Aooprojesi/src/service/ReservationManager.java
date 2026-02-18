package service;

import model.Reservation;
import model.Seat;
import model.User;
import model.Voyage;
import observer.ReservationObserver;

import java.util.ArrayList;
import java.util.List;

public class ReservationManager {
    private final List<Reservation> reservations = new ArrayList<>();
    private final List<ReservationObserver> observers = new ArrayList<>();

    public boolean reserveSeat(User user, Voyage voyage, int seatNumber) {
        for (Seat seat : voyage.getSeats()) {
            if (seat.getSeatNumber() == seatNumber && !seat.isReserved()) {
                seat.reserve();
                Reservation reservation = new Reservation(user, voyage, seat);
                reservations.add(reservation);
                notifyObservers(reservation);
                return true;
            }
        }
        return false;
    }

    public boolean cancelReservation(User user, Voyage voyage, int seatNumber) {
        Reservation toCancel = null;
        for (Reservation res : reservations) {
            if (res.getUser().equals(user) &&
                res.getVoyage().equals(voyage) &&
                res.getSeat().getSeatNumber() == seatNumber) {
                toCancel = res;
                break;
            }
        }

        if (toCancel != null) {
            toCancel.getSeat().cancel(); // koltuk boşaltılıyor
            reservations.remove(toCancel);
            return true;
        }
        return false;
    }

    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }

    public void addObserver(ReservationObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(Reservation reservation) {
        for (ReservationObserver observer : observers) {
            observer.update(reservation);
        }
    }
}
