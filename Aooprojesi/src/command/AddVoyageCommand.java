package command;

import command.factory.VoyageFactory;
import model.Voyage;
import service.VoyageList;

import java.time.LocalDateTime;

public class AddVoyageCommand implements Command {
    private final VoyageList voyageList;
    private final String type;
    private final String origin;
    private final String destination;
    private final LocalDateTime time;

    public AddVoyageCommand(VoyageList voyageList, String type, String origin, String destination, LocalDateTime time) {
        this.voyageList = voyageList;
        this.type = type;
        this.origin = origin;
        this.destination = destination;
        this.time = time;
    }

    @Override
    public void execute() {
        Voyage v = VoyageFactory.createVoyage(type, origin, destination, time);
        voyageList.addVoyage(v);
    }
}
