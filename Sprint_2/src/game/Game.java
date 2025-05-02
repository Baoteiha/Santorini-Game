package game;

import entities.Player;
import grounds.BoardConfiguration;
import grounds.GameBoard;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Player currentPlayer;
    private int turnCount;
    private List<Player> players = new ArrayList<Player>();
    private GameBoard board;

    public Game(int players, BoardConfiguration boardConfiguration) {
        initializePlayers(players);
        this.board = new GameBoard(boardConfiguration);

    }

    private void initializePlayers(int noOfPlayers) {
        for (int i = 0; i < noOfPlayers; i++) {
            players.add(new Player("Player " + i));
        }
    }

    public Player getCurrentPlayer() { return currentPlayer; }
    public GameBoard getBoard() { return board; }

    public boolean checkWinner() {
        return false;
    }

    public void run() {
        while (!checkWinner()) {
            currentPlayer.playTurn(this);
            nextPlayer();
        }
        System.out.println("Winner: " + currentPlayer.getName());
    }

    private void nextPlayer() {
        int index = players.indexOf(currentPlayer);
        currentPlayer = players.get((index + 1) % players.size());
    }
}
