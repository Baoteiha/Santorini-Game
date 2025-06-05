package abilities;

import entities.Player;
import entities.Worker;
import game.Game;
import grounds.Square;
import java.util.HashMap;
import java.util.Map;

public class ZeusCard extends GodCard {
    // Map to track which workers used Zeus's ability to build under themselves
    private Map<Worker, Square> usedZeusAbility;

    public ZeusCard() {
        super("Zeus", "Your Worker may build a block under itself, but if it builds a third block under itself, it won't be qualified as winner", "/main/resources/img/Zeus_Card.png");
        this.usedZeusAbility = new HashMap<>();
    }

    @Override
    public Square beforeMove(Game game, Player player) {
        return null;
    }

    @Override
    public boolean afterMove(Square choosenSquare, Square previousSquare) {
        for (Worker worker : usedZeusAbility.keySet()) {
            if (worker == choosenSquare.getWorker()){
                System.out.println(usedZeusAbility.remove(worker,previousSquare));
            }
        }
        return true;
    }

    @Override
    public Square beforeBuild(Game game, Player player) {
        return null;
    }

    @Override
    public boolean afterBuild(Square choosenSquare) {
        if (this.isUsing()) {
            Worker currentWorker = choosenSquare.getWorker();
            if (currentWorker != null && choosenSquare.getLevel() == 3) {
                usedZeusAbility.put(currentWorker, choosenSquare);
            }
        }
        return true;
    }

    @Override
    public boolean onWinCheck(Game game, Player player , Worker worker) {
        System.out.println(usedZeusAbility);
        return !usedZeusAbility.containsKey(worker);
    }
} 