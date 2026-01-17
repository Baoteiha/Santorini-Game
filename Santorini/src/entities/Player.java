package entities;

import abilities.GodCard;
import grounds.Square;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Worker> workers;
    private GodCard godCard;
    private Color color;

    private boolean canBuildAgain = false;
    private boolean canMoveAgain = false;

    private Square lastBuildSquare;
    private Square startingSquare;
    private Worker selectedWorker;


    public Player(String name, Color color) {
        this.name = name;
        this.workers = new ArrayList<>();
        this.color = color;
    }

    public void addWorker(Worker worker) {
        this.workers.add(worker);
    }

    public String getName() {
        return name;
    }

    public List<Worker> getWorkers() {
        return workers;
    }

    public GodCard getGodCard() {
        return godCard;
    }

    public void setGodCard(GodCard godCard) {
        this.godCard = godCard;
    }

    public Square getLastBuildSquare() {
        return lastBuildSquare;
    }

    public void setLastBuildSquare(Square lastBuildSquare) {
        this.lastBuildSquare = lastBuildSquare;
    }

    public Square getStartingSquare() {
        return startingSquare;
    }

    public void setStartingSquare(Square startingSquare) {
        this.startingSquare = startingSquare;
    }

    public Worker getSelectedWorker() {
        return selectedWorker;
    }

    public void setSelectedWorker(Worker selectedWorker) {
        this.selectedWorker = selectedWorker;
    }

    public Color getColor() {
        return color;
    }

    public void removeWorker(Worker worker) {
        this.workers.remove(worker);
        if (selectedWorker == worker) {
            selectedWorker = null;
        }
    }
}
