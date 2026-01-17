package game;

import abilities.ArtemisCard;
import abilities.DemeterCard;
import abilities.GodCard;
import abilities.ZeusCard;
import entities.Player;
import entities.Worker;
import grounds.BoardConfiguration;
import screens.GameBoard;
import grounds.Square;
import grounds.Step;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Game {
    private Player currentPlayer;
    private List<Player> players = new ArrayList<Player>();
    private Player winner;
    private onEventChangeListener listener;
    private PhaseManager phaseManager;
    private TurnManager turnManager;
    private TimerManager timerManager;
    List<GodCard> availableGodCards = new ArrayList<>();

    public Game(int players, BoardConfiguration boardConfiguration) {
        setUpGodCollection();
        initializePlayers(players);
        this.currentPlayer = this.players.get(0);
        GameBoard gameBoard = new GameBoard(boardConfiguration, this);
        this.listener = gameBoard;
        this.phaseManager = new PhaseManager(gameBoard);
        this.turnManager = new TurnManager(gameBoard, this.players);
        this.timerManager = new TimerManager(gameBoard);
        
        // Initialize timers for all players
        for (Player player : this.players) {
            this.timerManager.initializePlayerTimer(player);
        }
        
        gameBoard.setPhaseManager(this.phaseManager);
        gameBoard.setTurnManager(this.turnManager);
        gameBoard.setTimerManager(this.timerManager);
        gameBoard.drawBoard();
        // Start timer for the first player
        this.timerManager.startTimer(this.currentPlayer);
        
        listener.onPhaseChanged(this.phaseManager.getCurrentPhase());
        listener.onPlayerChanged(this.currentPlayer);
    }

    private void setUpGodCollection() {
        availableGodCards.add(new ArtemisCard());
        availableGodCards.add(new DemeterCard());
        availableGodCards.add(new ZeusCard());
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
            String workerImagePath = "/main/resources/img/worker" + player.getName().charAt(player.getName().length() - 1) + ".png";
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
                if (worker.getSquare().getLevel() == 3 && worker.getOwner().getGodCard().onWinCheck(this,worker.getOwner(), worker)) {
                    this.winner = currentPlayer;
                    return true;
                }
            }
        }
        if (squares.isEmpty()) {
            this.winner = turnManager.getNextPlayer(this);
            return true;
        }

        return false;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
        if (listener != null) {
            listener.onPlayerChanged(player);
        }
    }

    public Phase getCurrentPhase() {
        return phaseManager.getCurrentPhase();
    }

    public void setCurrentPhase(Phase phase) {
        phaseManager.setCurrentPhase(phase);
        listener.onPhaseChanged(phase);
    }

    public Step getCurrentStep() {
        return phaseManager.getCurrentStep();
    }

    public void setCurrentStep(Step step) {
        phaseManager.setCurrentStep(step);
    }

    public interface onEventChangeListener {
        void onPhaseChanged(Phase newPhase);
        void onPlayerChanged(Player newPlayer);
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }
}
