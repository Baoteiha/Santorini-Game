package entities;

import grounds.Square;

import java.util.Objects;

public class Worker {
    private int id;
    private Player owner;
    private Square square;
    private String image;
    private boolean disabled;
    private int disabledCounter;
    private int disabledTime;

    public Worker(Player owner, int id, String image) {
        this.owner = owner;
        this.id = id;
        this.image = image;
        this.disabled = false;
    }

    public void build(Square square) {
        square.addFloor();
    }

    public void moveTo(Square square) {
        square.setWorker(this);
        this.square = square;
    }

    public boolean canMoveTo(Square square) {
        return !square.getIsOccupied() && !square.hasDome() && (square.getLevel() - 1 <= this.square.getLevel());
    }

    public boolean canBuild(Square square) {
        return (!square.getIsOccupied() || (square.getWorker() == this && Objects.equals(this.owner.getGodCard().getName(), "Zeus") && this.owner.getGodCard().isUsing())) && !square.hasDome();
    }

    public int getID() {
        return id;
    }

    public Player getOwner() {
        return owner;
    }

    public Square getSquare() {
        return square;
    }

    public String getImage() {
        return image;
    }

    public void setDisabled(boolean disabled) {
        this.disabled = disabled;
    }

    public void increaseDisabledCounter() {
        this.disabledCounter++;
        if (this.disabledCounter == this.disabledTime) {
            this.setDisabled(false);
        }
    }
}
