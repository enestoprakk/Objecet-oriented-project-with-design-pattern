package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Voyage {
    protected String id;
    protected String origin;
    protected String destination;
    protected LocalDateTime departureTime;
    protected List<Seat> seats;

    public Voyage(String origin, String destination, LocalDateTime departureTime) {
        this.id = UUID.randomUUID().toString();
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.seats = new ArrayList<>();
        initSeats();
    }

    protected abstract void initSeats();
    public abstract String getType();
    public String getId() { return id; }
    public List<Seat> getSeats() { return seats; }
    public void showSeatMap() {
        for (Seat seat : seats) {
            System.out.print(seat + " ");
            if (seat.getSeatNumber() % 4 == 0) System.out.println();
        }
    }
    public String getSummary() {
        return getType() + " | " + origin + " → " + destination + " @ " + departureTime;
        
    }
    public abstract String getLayout();
}
