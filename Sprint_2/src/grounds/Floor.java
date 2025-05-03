package grounds;

public class Floor {
    private int level;
    private boolean hasDome;

    public Floor(int level) {
        this.level = level;
        this.hasDome = false;
    }

    public int getLevel() {
        return level;
    }

    public boolean getHasDome() {
        return hasDome;
    }
}
