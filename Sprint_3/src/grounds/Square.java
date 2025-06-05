package grounds;

import entities.Worker;
import screens.GameBoard;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Square {
    private List<Floor> floors = new ArrayList<>();
    private boolean hasDome;
    private int x, y;
    private Worker worker;
    private SquareType squareType;

    public Square(int x, int y, SquareType squareType) {
        this.x = x;
        this.y = y;
        this.squareType = squareType;
    }

    public String getName() {
        return "Square (" + x + ", " + y + ")";
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Worker getWorker() {
        return worker;
    }

    public void setWorker(Worker w) {
        this.worker = w;
    }

    public boolean getIsOccupied() {
        return worker != null;
    }

    public boolean hasDome() {
        return hasDome;
    }

    public void addFloor() {
        if (floors.size() < 4) {
            floors.add(new Floor(floors.size() + 1));
        }

        if (floors.size() == 4) {
            hasDome = true;
        }
    }

    public SquareType getSquareType() {
        return squareType;
    }

    public void setSquareType(SquareType squareType) {
        this.squareType = squareType;
    }

    public List<Square> getNeighboringSquares(GameBoard gameBoard) {
        List<Square> neighbors = new ArrayList<>();
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < dx.length; i++) {
            int newRow = x + dx[i];
            int newCol = y + dy[i];

            Point neighborPoint = new Point(newRow, newCol);
            if (gameBoard.getSquareMap().containsKey(neighborPoint)) {
                neighbors.add(gameBoard.getSquareMap().get(neighborPoint));
            }
        }
        return neighbors;
    }

    public int getLevel() {
        return floors.size();
    }
}
