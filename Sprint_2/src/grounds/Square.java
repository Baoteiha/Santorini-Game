package grounds;

import entities.Worker;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Square {
    private List<Floor> floors = new ArrayList<>();
    private boolean hasDome;
    private int x, y;
    private Worker worker;

    public Square(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public String getName() {
        return "Square (" + x + ", " + y + ")";
    }

    public Worker getWorker() { return worker; }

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
        if (floors.size() < 3) {
            floors.add(new Floor(floors.size() + 1));
        } else if (!hasDome) {
            hasDome = true;
        }
    }

    public List<Square> getNeighboringSquares(int row, int col, GameBoard gameBoard) {
        List<Square> neighbors = new ArrayList<>();
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < dx.length; i++) {
            int newRow = row + dx[i];
            int newCol = col + dy[i];

            Point neighborPoint = new Point(newRow, newCol);
            if (gameBoard.getSquareMap().containsKey(neighborPoint)) {
                neighbors.add(gameBoard.getSquareMap().get(neighborPoint));
            }
        }
        return neighbors;
    }
}
