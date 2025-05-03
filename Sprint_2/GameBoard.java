package Sprint2;



public class GameBoard {
    private int size;
    private Cell[][] cells;

    public GameBoard(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        initializeBoard();
    }

    public void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cells[i][j] = new Cell(i, j);
            }
        }
    }

    public boolean isValidPosition(int x, int y) {
        return x >= 0 && y >= 0 && x < size && y < size;
    }

    public Cell getCell(int x, int y) {
        if (!isValidPosition(x, y)) return null;
        return cells[x][y];
    }
}

