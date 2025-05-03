package entities;

import abilities.GodCard;
import game.Game;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Worker> workers;
    private GodCard godCard;

    public Player(String name) {
        this.name = name;
        this.workers = new ArrayList<>();
    }

    public void addWorker(Worker worker) {
        this.workers.add(worker);
    }
    public String getName() { return name; }
    public List<Worker> getWorkers() { return workers; }
}
