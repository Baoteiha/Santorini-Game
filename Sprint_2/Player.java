package Sprint2;

import java.util.*;

public class Player {
    private String name;
    private List<Worker> workers;
    private GodCard godCard;

    public Player(String name) {
        this.name = name;
        this.workers = new ArrayList<>();
    }

    public void addWorker(Worker worker) {
        workers.add(worker);
    }

    public void assignWorker(Worker worker) {
        workers.add(worker);
    }

    public void assignGodCard(GodCard card) {
        this.godCard = card;
    }

    public List<Worker> getWorkers() {
        return workers;
    }

    public GodCard getGodCard() {
        return godCard;
    }

    public String getName() {
        return name;
    }

    public void build(Cell target) {
        if (!target.canBuild()) {
            System.out.println("Cannot build here.");
            return;
        }
        target.buildLevel();
    }
}
