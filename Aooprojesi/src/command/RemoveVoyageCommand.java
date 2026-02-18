// RemoveVoyageCommand.java (auto-generated placeholder)
package command;

import service.VoyageList;

public class RemoveVoyageCommand implements Command {
    private final VoyageList voyageList;
    private final int index;

    public RemoveVoyageCommand(VoyageList voyageList, int index) {
        this.voyageList = voyageList;
        this.index = index;
    }

    @Override
    public void execute() {
        voyageList.removeVoyage(index);
    }
}
