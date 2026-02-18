package model;

import java.time.LocalDateTime;

public class BusVoyage extends Voyage {
    public BusVoyage(String origin, String destination, LocalDateTime departureTime) {
        super(origin, destination, departureTime);
    }

    @Override
    protected void initSeats() {
        for (int i = 1; i <= 40; i++) {
            seats.add(new Seat(i));
        }
    }

    @Override
    public String getType() {
        return "bus";
    }

    @Override
    public String getLayout() {
        return "2+2";
    }
}
