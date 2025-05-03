package Sprint2;

public class ArtemisAbility implements IGodAbility {
    private Cell initialMoveCell;
    private boolean movedOnce = false;

    @Override
    public boolean beforeMove(Worker worker, Cell target) {
        if (!movedOnce) {
            // First move: Allow it
            return true;
        } else {
            // Second move: Ensure it's not back to the initial position
            return !target.equals(initialMoveCell);
        }
    }

    @Override
    public void afterMove(Worker worker, Cell target) {
        if (!movedOnce) {
            // Remember initial position after the first move
            initialMoveCell = worker.getCurrentCell();
             // Mark that the worker has moved once
            
        }
        // After the second move, don't allow more moves
    }

    @Override
    public boolean beforeBuild(Player player, Cell target) {
        return true; // Artemis does not affect building
    }

    @Override
    public void afterBuild(Player player, Cell target) {
        // No special action required after building
    }

    @Override
    public void onTurnStart() {

    }

    @Override
    public void onTurnEnd() {
        movedOnce = false;  // Reset at the start of the turn
        initialMoveCell = null;
        // No special action required at the end of the turn
    }

    public boolean isSecondAvailable() {
        if (!movedOnce) {
            movedOnce = true;
            return false;
        } // true if first move has been made
        else return movedOnce;
    }
}
