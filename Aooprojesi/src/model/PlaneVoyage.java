package model;

import java.time.LocalDateTime;

public class PlaneVoyage extends Voyage {
    public PlaneVoyage(String origin, String destination, LocalDateTime departureTime) {
        super(origin, destination, departureTime);
    }

    @Override
    protected void initSeats() {
        for (int i = 1; i <= 120; i++) {
            seats.add(new Seat(i));
        }
    }

    @Override
    public String getType() {
        return "plane";
    }

    @Override
    public String getLayout() {
        return "3+3";
    }
}
