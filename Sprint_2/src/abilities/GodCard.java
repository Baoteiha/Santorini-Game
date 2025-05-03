package abilities;

import entities.Player;
import game.Game;
import grounds.Square;

public abstract class GodCard {
    private String name;
    private String description;
    private String image;

    public GodCard (String name, String description, String image) {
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

    public abstract Square beforeMove(Game game, Player player);
    public abstract boolean afterMove(Square choosenSquare);
    public abstract Square beforeBuild(Game game, Player player);
    public abstract boolean afterBuild(Square choosenSquare);
    public abstract boolean onWinCheck(Game game, Player player);
}
