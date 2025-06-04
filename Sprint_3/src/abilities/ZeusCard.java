package abilities;

import entities.Player;
import entities.Worker;
import game.Game;
import grounds.Square;

public class ZeusCard extends GodCard {
    public ZeusCard() {
        super("Zeus", "Your Worker may build a block under itself, but if it builds a third block under itself, it won't be qualified as winner", "/main/resources/img/Zeus_Card.png");
    }

    @Override
    public Square beforeMove(Game game, Player player) {
        return null;
    }

    @Override
    public boolean afterMove(Square choosenSquare) {
        return true;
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
    public boolean onWinCheck(Game game, Player player) {
        System.out.println(player.getSelectedWorker());
        Worker currentWorker = player.getSelectedWorker();
        Square currentSquare = currentWorker.getSquare();
        
        if (currentSquare != null && currentSquare.getLevel() == 3) {
            return !this.isUsing();
        }
        return false;
    }
} 