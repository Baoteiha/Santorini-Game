package Sprint2;

public class DemeterAbility implements IGodAbility {

    private Cell firstBuildCell;
    private boolean builtOnce = false;

    @Override
    public boolean beforeMove(Worker worker, Cell target) {
        return true; // Demeter does not affect movement
    }

    @Override
    public void afterMove(Worker worker, Cell target) {
        // No action required after moving
    }

    @Override
    public boolean beforeBuild(Player player, Cell target) {
        if (!builtOnce) {
            return true; // First build is always allowed
        } else {
            // Second build: make sure it's not the same as the first one
            return !target.equals(firstBuildCell);
        }
    }

    @Override
    public void afterBuild(Player player, Cell target) {
        if (!builtOnce) {
            firstBuildCell = target;
        } else {
            // After second build, prevent further builds this turn
        }
    }

    @Override
    public void onTurnStart() {

    }

    @Override
    public void onTurnEnd() {
        builtOnce = false;
        firstBuildCell = null;
        // No additional cleanup needed
    }

    public boolean isSecondAvailable() {
        if (!builtOnce) {
            builtOnce = true;
            return false;
        } // true if first building has been made
        else return builtOnce;
    }
}
