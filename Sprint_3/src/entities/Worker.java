package entities;

import grounds.Square;
import grounds.SquareType;

import java.util.Objects;

public class Worker {
    private int id;
    private Player owner;
    private Square square;
    private String image;
    private boolean disabled;
    private int disabledRoundsLeft;

    public Worker(Player owner, int id, String image) {
        this.owner = owner;
        this.id = id;
        this.image = image;
        this.disabled = false;
        this.disabledRoundsLeft = 0;
    }

    public void build(Square square) {
        square.addFloor();
    }

    public void moveTo(Square square) {
        if (square.getSquareType() == SquareType.SEA) {
            this.owner.removeWorker(this);
            return;
        } else if (square.getSquareType() == SquareType.FOREST) {
            this.disabled = true;
            this.disabledRoundsLeft = 3;
        }

        if (this.square != null) {
            this.square.setWorker(null);
        }
        square.setWorker(this);
        this.square = square;
    }

    public boolean canMoveTo(Square square) {
        if (disabled) {
            return false;
        }

        // Can't move to sea squares
        if (square.getSquareType() == SquareType.SEA) {
            return !square.getIsOccupied() && !square.hasDome();
        }

        return !square.getIsOccupied() && !square.hasDome() && (square.getLevel() - 1 <= this.square.getLevel());
    }

    public boolean canBuild(Square square) {
        if (disabled) {
            return false;
        }
        if (square.getSquareType() == SquareType.SEA) {
            return false;
        }

        return (!square.getIsOccupied() || (square.getWorker() == this && Objects.equals(this.owner.getGodCard().getName(), "Zeus") && this.owner.getGodCard().isUsing())) && !square.hasDome();
    }

    public void decrementDisabledRounds() {
        if (disabled && disabledRoundsLeft > 0) {
            disabledRoundsLeft--;
            if (disabledRoundsLeft == 0) {
                disabled = false;
            }
        }
    }

    public boolean isDisabled() {
        return disabled;
    }

    public int getDisabledRoundsLeft() {
        return disabledRoundsLeft;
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
}
