package entities;

import abilities.GodCard;
import game.Game;

import java.util.List;

public class Player {
    private String name;
    private List<Worker> workers;
    private GodCard godCard;

    public Player(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<Worker> getWorkers(int id) { return workers; }
    public void playTurn(Game game) {

    }
}
