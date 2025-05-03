package game;

import entities.Player;
import entities.Worker;
import grounds.BoardConfiguration;
import grounds.GameBoard;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Player currentPlayer;
    private List<Player> players = new ArrayList<Player>();
    private Player winner;
    private Phase currentPhase;
    private onEventChangeListener listener;

    public Game(int players, BoardConfiguration boardConfiguration) {
        this.listener = new GameBoard(boardConfiguration, this);
        initializePlayers(players);
        this.currentPhase = Phase.SETUP;
        this.currentPlayer = this.players.get(0);
        listener.onPhaseChanged(this.currentPhase);
        listener.onPlayerChanged(this.currentPlayer);
    }

    private void initializePlayers(int noOfPlayers) {
        for (int i = 0; i < noOfPlayers; i++) {
            players.add(new Player("Player " + (i + 1)));
        }
        for (Player player : players) {
            Worker worker1 = new Worker(player, 1, "/img/worker" + player.getName().charAt(player.getName().length()-1) + ".png");
            Worker worker2 = new Worker(player, 2, "/img/worker" + player.getName().charAt(player.getName().length()-1) + ".png");
            player.addWorker(worker1);
            player.addWorker(worker2);
        }
    }

    public boolean checkWinner() {
        for (Worker worker : currentPlayer.getWorkers()) {
            if (worker.getSquare() != null && worker.getSquare().getLevel() == 3){
                this.winner = currentPlayer;
                return true;
            }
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
            }
        } else if (currentPhase == Phase.MOVE) {
            currentPhase = Phase.BUILD;
            listener.onPhaseChanged(currentPhase);
        } else if (currentPhase == Phase.BUILD) {
            currentPhase = Phase.MOVE;
            nextPlayer();
            listener.onPhaseChanged(currentPhase);
        }
        listener.onPlayerChanged(currentPlayer);
    }

    public interface onEventChangeListener {
        void onPhaseChanged(Phase newPhase);
        void onPlayerChanged(Player newPlayer);
    }



}
