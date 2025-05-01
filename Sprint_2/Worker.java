package Sprint2;

public class Worker {
    private int id;
    private Player owner;
    private Cell currentCell;

    // Original constructor
    public Worker(int id, Player owner) {
        this.id = id;
        this.owner = owner;
    }

    // New constructor for manual placement
    public Worker(Player owner, Cell cell) {
        this.id = -1; // or auto-generate
        this.owner = owner;
        this.currentCell = cell;
        cell.setWorker(this);
    }

    public int getId() {
        return id;
    }

    public Player getOwner() {
        return owner;
    }

    public Cell getCurrentCell() {
        return currentCell;
    }

    public void moveTo(Cell target) {
        if (currentCell != null) {
            currentCell.setWorker(null);
        }
        target.setWorker(this);
        currentCell = target;
    }

    public boolean canMoveTo(Cell target) {
        if (target.isOccupied()) return false;
        if (target.hasDome()) return false;

        int dx = Math.abs(currentCell.getX() - target.getX());
        int dy = Math.abs(currentCell.getY() - target.getY());

        if (dx > 1 || dy > 1) return false;

        int heightDiff = target.getLevel() - currentCell.getLevel();
        return heightDiff <= 1;
    }

    public void setPosition(Cell cell) {
        if (this.currentCell != null) {
            this.currentCell.setWorker(null); // Remove from old cell
        }
        this.currentCell = cell;
        cell.setWorker(this); // Set this worker on the new cell
    }

    
}
