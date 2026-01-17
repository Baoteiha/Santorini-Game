package abilities;

import entities.Player;
import entities.Worker;
import game.Game;
import grounds.Square;


public class DemeterCard extends GodCard {
    private Square lastBuildSquare;

    public DemeterCard() {
        super("Demeter", "Your Worker may build one additional time, but not on the same space", "/main/resources/img/Demeter_Card.png");
    }

    @Override
    public Square beforeMove(Game game, Player player) {
        return null;
    }

    @Override
    public boolean afterMove(Square choosenSquare, Square previousSquare) {
        return true;
    }

    @Override
    public Square beforeBuild(Game game, Player player) {
        return lastBuildSquare;
    }

    @Override
    public boolean afterBuild(Square choosenSquare) {
        if (!this.isUsing()) {
            return true;
        }
        if (lastBuildSquare == null) {
            this.lastBuildSquare = choosenSquare;
            return false;
        } else {
            this.lastBuildSquare = null;
            return true;
        }
    }

    @Override
    public boolean onWinCheck(Game game, Player player, Worker worker) {
        return true;
    }
}
