package Sprint2;

public interface IGodAbility {
    // Called before attempting to move
    boolean beforeMove(Worker worker, Cell target);

    // Called after a successful move
    void afterMove(Worker worker, Cell target);

    // Called before building
    boolean beforeBuild(Player player, Cell target);

    // Called after a successful build
    void afterBuild(Player player, Cell target);

    // Called at the start of the turn to reset internal flags
    void onTurnStart();

    // Called at the end of a turn
    void onTurnEnd();

    default boolean isSecondAvailable() {
        return false; // default for non-Artemis abilities
    }
}
