package abilities;
import entities.Player;
import game.Game;

public class ArtemisCard extends GodCard {
    public ArtemisCard() {
        super("Artemis","Your Worker may move one additional time, but not back to its initial space");
    }

    @Override
    public void beforeMove(Game game, Player player) {

    }

    @Override
    public void afterMove(Game game, Player player) {

    }

    @Override
    public void beforeBuild(Game game, Player player) {

    }

    @Override
    public void afterBuild(Game game, Player player) {

    }

    @Override
    public void onWinCheck(Game game, Player player) {

    }
}
