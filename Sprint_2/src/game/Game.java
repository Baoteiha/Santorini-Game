package game;

import abilities.ArtemisCard;
import abilities.DemeterCard;
import abilities.GodCard;
import entities.Player;
import entities.Worker;
import grounds.BoardConfiguration;
import grounds.GameBoard;
import grounds.Square;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private Player currentPlayer;
    private List<Player> players = new ArrayList<Player>();
    private Player winner;
    private Phase currentPhase;
    private onEventChangeListener listener;
    List<GodCard> availableGodCards = new ArrayList<>();

    public Game(int players, BoardConfiguration boardConfiguration) {
        this.listener = new GameBoard(boardConfiguration, this);
        setUpGodCollection();
        initializePlayers(players);
        this.currentPhase = Phase.SETUP;
        this.currentPlayer = this.players.get(0);
        listener.onPhaseChanged(this.currentPhase);
        listener.onPlayerChanged(this.currentPlayer);
    }

    private void setUpGodCollection() {
        availableGodCards.add(new ArtemisCard());
        availableGodCards.add(new DemeterCard());
    }

    private void initializePlayers(int noOfPlayers) {
        List<Color> colors = new ArrayList<>();
        colors.add(Color.BLUE);
        colors.add(Color.RED);
        for (int i = 0; i < noOfPlayers; i++) {
            players.add(new Player("Player " + (i + 1), colors.get(i)));
        }
        Collections.shuffle(availableGodCards);

        for (Player player : players) {
            GodCard godCard = availableGodCards.remove(0);
            player.setGodCard(godCard);

            String workerImagePath = "/img/worker" + player.getName().charAt(player.getName().length() - 1) + ".png";
            Worker worker1 = new Worker(player, 1, workerImagePath);
            Worker worker2 = new Worker(player, 2, workerImagePath);
            player.addWorker(worker1);
            player.addWorker(worker2);
        }

    }

    public boolean checkWinner(GameBoard gameBoard) {
        List<Square> squares = new ArrayList<>();
        for (Worker worker : currentPlayer.getWorkers()) {
            if (worker.getSquare() != null) {
                List<Square> neighboringSquares = worker.getSquare().getNeighboringSquares(gameBoard);
                for (Square neighbor : neighboringSquares) {
                    if (worker.canMoveTo(neighbor)) {
                        squares.add(neighbor);
                    }
                }
                if (worker.getSquare().getLevel() == 3) {
                    this.winner = currentPlayer;
                    return true;
                }
            }
        }
        if (squares.isEmpty()) {
            this.winner = getNextPlayer();
            return true;
        }


        return false;
    }

    private void nextPlayer() {
        int index = players.indexOf(currentPlayer);
        currentPlayer = players.get((index + 1) % players.size());
    }

    private Player getNextPlayer() {
        int index = players.indexOf(currentPlayer);
        return players.get((index + 1) % players.size());
    }


    private boolean allWorkersPlaced() {
        for (Player player : players) {
            for (Worker worker : player.getWorkers()) {
                if (worker.getSquare() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    public void onPlayerActionComplete() {
        if (currentPhase == Phase.SETUP) {
            if (allWorkersPlaced()) {
                currentPhase = Phase.MOVE;
                currentPlayer = getNextPlayer();
                listener.onPhaseChanged(currentPhase);
                listener.onPlayerChanged(currentPlayer);
            } else {
                nextPlayer();
                listener.onPlayerChanged(currentPlayer);
            }
        } else if (currentPhase == Phase.MOVE) {
            currentPhase = Phase.BUILD;
            listener.onPhaseChanged(currentPhase);
        } else if (currentPhase == Phase.BUILD) {
            currentPhase = Phase.MOVE;
            nextPlayer();
            listener.onPhaseChanged(currentPhase);
            listener.onPlayerChanged(currentPlayer);
        }
    }

    public interface onEventChangeListener {
        void onPhaseChanged(Phase newPhase);

        void onPlayerChanged(Player newPlayer);
    }
}
