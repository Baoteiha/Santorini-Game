package abilities;

import entities.Player;
import entities.Worker;
import game.Game;
import grounds.Square;

public class ArtemisCard extends GodCard {
    private Square startingSquare;

    public ArtemisCard() {
        super("Artemis", "Your Worker may move one additional time, but not back to its initial space", "/main/resources/img/Artemis_Card.png");
    }

    @Override
    public Square beforeMove(Game game, Player player) {
        return this.startingSquare;
    }

    @Override
    public boolean afterMove(Square choosenSquare, Square previousSquare) {
        if (!this.isUsing()) {
            return true;
        }
        if (startingSquare == null) {
            this.startingSquare = previousSquare;
            return false;
        } else {
            this.startingSquare = null;
            return true;
        }
    }

    @Override
    public Square beforeBuild(Game game, Player player) {
        return null;
    }

    @Override
    public boolean afterBuild(Square choosenSquare) {
        return true;
    }

    @Override
    public boolean onWinCheck(Game game, Player player , Worker worker) {
        return true;
    }
}
