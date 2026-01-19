package ToCruz.Logs;

import java.util.ArrayList;
import java.util.List;

public class MissionLog {
    private List<EntryAnalysis> entryAnalysis = new ArrayList<>();
    private List<MovementLog> movements = new ArrayList<>();
    private String bestEntry;
    private String missionResult;

    public void setBestEntry(String bestEntry) {
        this.bestEntry = bestEntry;
    }

    public void addEntryAnalysis(EntryAnalysis analysis) {
        this.entryAnalysis.add(analysis);
    }

    public void addMovement(MovementLog movement) {
        this.movements.add(movement);
    }

    public void setMissionResult(String result) {
        this.missionResult = result;
    }
}
