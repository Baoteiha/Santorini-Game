package entities;

import grounds.Square;

public class Worker {
    private int id;
    private Player owner;
    private int x;
    private int y;

    public Worker(Player owner, int id) {
        this.owner = owner;
        this.id = id;
    }

    public void build(Square square) {
        if (!square.getIsOccupied() && !square.hasDome()) {
            square.addFloor();
            System.out.println("Worker " + id + " built on " + square.getName());
        }
    }

    public void moveTo(Square square) {
        if (!square.getIsOccupied()) {
            square.setWorker(this);
            System.out.println("Worker " + id + " moved to " + square.getName());
        }
    }
}
