// src/model/Reservation.java
package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private final String id;
    private final User user;
    private final Voyage voyage;
    private final Seat seat;
    private final LocalDateTime createdAt;

    public Reservation(User user, Voyage voyage, Seat seat) {
        this.id = UUID.randomUUID().toString();
        this.user = user;
        this.voyage = voyage;
        this.seat = seat;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public User getUser() { return user; }
    public Voyage getVoyage() { return voyage; }
    public Seat getSeat() { return seat; }

    @Override
    public String toString() {
    return "Reservation #" + id.substring(0, 6) +
           " | " + voyage.getSummary() +
           " | Seat: " + seat.getSeatNumber() +
           " | Date: " + createdAt.toString();
}
}
