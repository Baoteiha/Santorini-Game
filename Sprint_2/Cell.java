package Sprint2;

public class Cell {
    private int x;
    private int y;
    private int level;
    private Worker worker;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.level = 0;
        this.worker = null;
    }

    public boolean isOccupied() {
        return worker != null;
    }

    public Worker getWorker() {
        return worker;
    }

    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    public int getLevel() {
        return level;
    }

    public void buildLevel() {
        if (level < 4) {
            level++;
        }
    }

    public boolean canBuild() {
        return !isOccupied() && level < 4;
    }

    public boolean hasDome() {
        return level == 4;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Cell cell = (Cell) obj;
    return x == cell.x && y == cell.y;
}

}
