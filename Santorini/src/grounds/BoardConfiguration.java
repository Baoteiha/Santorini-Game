package grounds;

public enum BoardConfiguration {
    _5X5(5),
    _4X4(4),
    _3X3(3);
    private final int value;

    BoardConfiguration(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value + "X" + value;
    }
}