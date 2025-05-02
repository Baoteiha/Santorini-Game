package abilities;

import entities.Player;
import game.Game;


public class DemeterCard extends GodCard{
    public DemeterCard() {
        super("Demeter","Your Worker may build one additional time, but not on the same space");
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
