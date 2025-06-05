package abilities;

import entities.Player;
import entities.Worker;
import game.Game;
import grounds.Square;

public abstract class GodCard {
    private String name;
    private String description;
    private String image;
    protected boolean using;

    public GodCard(String name, String description, String image) {
        this.name = name;
        this.description = description;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }

    public boolean isUsing() {
        return using;
    }

    public void setUsing(boolean using) {
        this.using = using;
    }

    public abstract Square beforeMove(Game game, Player player);

    public abstract boolean afterMove(Square choosenSquare, Square previousSquare);

    public abstract Square beforeBuild(Game game, Player player);

    public abstract boolean afterBuild(Square choosenSquare);

    public abstract boolean onWinCheck(Game game, Player player, Worker worker);
}
