package command.factory;
import model.*;
import java.time.LocalDateTime;

public class VoyageFactory {
    public static Voyage createVoyage(String type, String origin, String destination, LocalDateTime departureTime) {
    switch (type.toLowerCase()) {
        case "bus":
            return new BusVoyage(origin, destination, departureTime);
        case "plane":
            return new PlaneVoyage(origin, destination, departureTime);
        default:
            throw new IllegalArgumentException("Unknown voyage type: " + type);
    }
}
}