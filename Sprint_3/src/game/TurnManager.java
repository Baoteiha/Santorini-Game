package game;

import entities.Player;
import entities.Worker;
import screens.EndScreen;
import screens.GameBoard;

import javax.swing.*;
import java.util.List;

public class TurnManager {
    private final GameBoard gameBoard;
    private final List<Player> players;

    public TurnManager(GameBoard gameBoard, List<Player> players) {
        this.gameBoard = gameBoard;
        this.players = players;
    }

    public void handleActionCompletion(Game game) {
        if (game.getCurrentPhase() == Phase.SETUP) {
            if (allWorkersPlaced()) {
                game.setCurrentPhase(Phase.MOVE);
                advanceToNextPlayer(game);
            } else {
                advanceToNextPlayer(game);
            }
        } else if (game.getCurrentPhase() == Phase.MOVE) {
            game.setCurrentPhase(Phase.BUILD);
        } else if (game.getCurrentPhase() == Phase.BUILD) {
            game.setCurrentPhase(Phase.MOVE);
            advanceToNextPlayer(game);
        }
    }

    public void advanceToNextPlayer(Game game) {
        int currentIndex = players.indexOf(game.getCurrentPlayer());
        Player nextPlayer = players.get((currentIndex + 1) % players.size());
        
        // Update disabled rounds counter for all workers of the current player
        for (Worker worker : game.getCurrentPlayer().getWorkers()) {
            if (worker.isDisabled()) {
                worker.decrementDisabledRounds();
            }
        }

        game.setCurrentPlayer(nextPlayer);
        if (game.checkWinner(gameBoard) && game.getCurrentPhase() != Phase.SETUP) {
            EndScreen endScreen = new EndScreen(game.getWinner());
            endScreen.setVisible(true);
            gameBoard.dispose();
        }
    }

    public Player getNextPlayer(Game game) {
        int currentIndex = players.indexOf(game.getCurrentPlayer());
        return players.get((currentIndex + 1) % players.size());
    }

    public void promptGodAbility(Game game) {
        if (game.getCurrentPhase() != Phase.SETUP) {
            Player currentPlayer = game.getCurrentPlayer();
            currentPlayer.getGodCard().setUsing(promptUseGodAbility(currentPlayer.getGodCard().getName()));
        }
    }

    private boolean promptUseGodAbility(String abilityName) {
        int result = JOptionPane.showConfirmDialog(
                gameBoard,
                "Do you want to use your " + abilityName + " ability?",
                "God Power Activation",
                JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }

    public boolean allWorkersPlaced() {
        return players.stream()
                .flatMap(p -> p.getWorkers().stream())
                .allMatch(w -> w.getSquare() != null);
    }
}
