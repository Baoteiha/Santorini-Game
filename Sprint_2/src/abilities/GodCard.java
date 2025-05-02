package abilities;

import entities.Player;
import game.Game;

public abstract class GodCard {
    private String name;
    private String description;
    public GodCard (String name, String description) {
        this.name = name;
        this.description = description;
    }
    public abstract void beforeMove(Game game, Player player);
    public abstract void afterMove(Game game, Player player);
    public abstract void beforeBuild(Game game, Player player);
    public abstract void afterBuild(Game game, Player player);
    public abstract void onWinCheck(Game game, Player player);
}
