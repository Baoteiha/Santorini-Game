package game;

import entities.Player;
import screens.EndScreen;
import screens.GameBoard;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class TimerManager {
    private static final int INITIAL_TIME = 15 * 60;
    private final Map<Player, Integer> playerTimers;
    private final GameBoard gameBoard;
    private Timer activeTimer;
    private Player currentPlayer;

    public TimerManager(GameBoard gameBoard) {
        this.gameBoard = gameBoard;
        this.playerTimers = new HashMap<>();
    }

    public void initializePlayerTimer(Player player) {
        playerTimers.put(player, INITIAL_TIME);
    }

    public void startTimer(Player player) {
        currentPlayer = player;
        if (activeTimer != null) {
            activeTimer.stop();
        }

        activeTimer = new Timer(1000, e -> {
            int timeLeft = playerTimers.get(currentPlayer);
            if (timeLeft > 0) {
                playerTimers.put(currentPlayer, timeLeft - 1);
                gameBoard.updateTimerDisplay();
            } else {
                activeTimer.stop();
                handleTimeOut();
            }
        });
        activeTimer.start();
    }

    public void stopTimer() {
        if (activeTimer != null) {
            activeTimer.stop();
        }
    }

    public void switchTimer(Player newPlayer) {
        stopTimer();
        startTimer(newPlayer);
    }

    private void handleTimeOut() {
        if (currentPlayer != null) {
            EndScreen endScreen = new EndScreen(getWinner());
            endScreen.setVisible(true);
            gameBoard.dispose();
        }
    }

    private Player getWinner() {
        for (Player player : playerTimers.keySet()) {
            if (player != currentPlayer) {
                return player;
            }
        }
        return null;
    }

    public String getFormattedTime(Player player) {
        int timeLeft = playerTimers.getOrDefault(player, INITIAL_TIME);
        int minutes = timeLeft / 60;
        int seconds = timeLeft % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
} 