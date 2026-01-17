package screens;

import entities.Player;
import entities.Worker;
import game.Game;
import game.Phase;
import game.PhaseManager;
import game.TurnManager;
import game.TimerManager;
import grounds.BoardConfiguration;
import grounds.CircleIcon;
import grounds.Square;
import grounds.SquareType;
import grounds.Step;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

public class GameBoard extends JFrame implements Game.onEventChangeListener {
    private Map<Point, Square> squareMap;
    private BoardConfiguration boardConfiguration;
    private JPanel gridPanel;
    private JLabel infoLabel;
    private JLabel currentPlayerLabel;
    private JLabel selectedWorkerLabel;
    private JLabel currentPhaseLabel;
    private JLabel actionLabel;
    private JLabel godCardImageLabel;
    private Map<Player, JLabel> playerTimerLabels;
    private PhaseManager phaseManager;
    private TurnManager turnManager;
    private TimerManager timerManager;
    private Game game;
    private JButton undoButton;

    public GameBoard(BoardConfiguration boardConfiguration, Game game) {
        this.boardConfiguration = boardConfiguration;
        this.game = game;
        this.playerTimerLabels = new HashMap<>();
        setTitle("Santorini Game Board");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        squareMap = new HashMap<>();
        gridPanel = new JPanel(new GridLayout(boardConfiguration.getValue(), boardConfiguration.getValue()));
        
        // Create a random number generator
        Random random = new Random();
        
        // Calculate the number of special squares (20% of total squares)
        int totalSquares = boardConfiguration.getValue() * boardConfiguration.getValue();
        int specialSquares = totalSquares * 20 / 100;
        int seaSquares = specialSquares / 2;
        int forestSquares = specialSquares - seaSquares;
        
        // Create lists to track coordinates
        ArrayList<Point> availableCoords = new ArrayList<>();
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                availableCoords.add(new Point(row, col));
            }
        }
        
        // Shuffle the coordinates
        Collections.shuffle(availableCoords);
        
        // Create all squares as normal first
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                Square square = new Square(row, col, SquareType.NORMAL);
                squareMap.put(new Point(row, col), square);
            }
        }
        
        // Assign sea squares
        for (int i = 0; i < seaSquares; i++) {
            Point coord = availableCoords.remove(0);
            squareMap.get(coord).setSquareType(SquareType.SEA);
        }
        
        // Assign forest squares
        for (int i = 0; i < forestSquares; i++) {
            Point coord = availableCoords.remove(0);
            squareMap.get(coord).setSquareType(SquareType.FOREST);
        }
        
        // Create the grid
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                Square square = squareMap.get(new Point(row, col));
                JButton cellButton = new JButton();
                cellButton.setBackground(Color.WHITE);
                cellButton.setPreferredSize(new Dimension(80, 80));
                int finalRow = row;
                int finalCol = col;
                cellButton.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleCellClick(finalRow, finalCol);
                    }
                });

                gridPanel.add(cellButton);
            }
        }

        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(250, 800));
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(new Color(0xDDEEFF));

        infoLabel = new JLabel("Game Info");
        currentPlayerLabel = new JLabel("Current Player: None");
        selectedWorkerLabel = new JLabel("Selected Worker: None");
        currentPhaseLabel = new JLabel("Phase: SETUP");
        actionLabel = new JLabel("Action: None");
        godCardImageLabel = new JLabel();
        godCardImageLabel.setHorizontalAlignment(JLabel.CENTER);
        godCardImageLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Create Undo Selection button
        undoButton = new JButton("Undo Selection");
        undoButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        undoButton.setMaximumSize(new Dimension(150, 30));
        undoButton.setEnabled(false);
        undoButton.addActionListener(e -> {
            phaseManager.handleUndoSelection(game);
            drawBoard();
        });

        Font labelFont = new Font("Serif", Font.BOLD, 16);
        for (JLabel label : Arrays.asList(infoLabel, currentPlayerLabel, selectedWorkerLabel, currentPhaseLabel, actionLabel)) {
            label.setFont(labelFont);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            sidePanel.add(label);
        }

        // Add Undo button after the info labels
        sidePanel.add(Box.createVerticalStrut(10));
        sidePanel.add(undoButton);
        sidePanel.add(Box.createVerticalStrut(10));

        // Add timer labels for each player
        sidePanel.add(new JSeparator());
        sidePanel.add(Box.createVerticalStrut(20));

        JLabel timersTitle = new JLabel("Player Timers");
        timersTitle.setFont(labelFont);
        timersTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidePanel.add(timersTitle);

        for (Player player : game.getPlayers()) {
            JLabel timerLabel = new JLabel(player.getName() + ": 15:00");
            timerLabel.setFont(labelFont);
            timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            playerTimerLabels.put(player, timerLabel);
            sidePanel.add(timerLabel);
        }

        sidePanel.add(Box.createVerticalStrut(20));
        sidePanel.add(new JSeparator());
        sidePanel.add(Box.createVerticalStrut(20));

        godCardImageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidePanel.add(godCardImageLabel);

        add(gridPanel, BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);
        setVisible(true);

        // Draw the board immediately after initialization
    }

    private void handleCellClick(int row, int col) {
        Square clickedSquare = squareMap.get(new Point(row, col));
        if (clickedSquare == null) return;

        boolean actionComplete = phaseManager.handlePhase(game, clickedSquare);
        drawBoard();
        if (actionComplete) {
            turnManager.handleActionCompletion(game);
        }
    }

    public void drawBoard() {
        gridPanel.removeAll();
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                Square square = squareMap.get(new Point(row, col));
                JButton cellButton = new JButton();

                // Set background color based on square type
                if (phaseManager.getHighlightMoves().contains(new Point(row, col))) {
                    cellButton.setBackground(Color.GREEN);
                } else if (square.getIsOccupied()) {
                    Worker worker = square.getWorker();
                    cellButton.setIcon(new CircleIcon(worker.getOwner().getColor(), 30));
                    // Show disabled workers with a different background
                    if (worker.isDisabled()) {
                        cellButton.setBackground(new Color(255, 200, 200)); // Light red for disabled workers
                    } else {
                        cellButton.setBackground(Color.WHITE);
                    }
                } else if (square.hasDome()) {
                    cellButton.setBackground(Color.DARK_GRAY);
                } else {
                    switch (square.getSquareType()) {
                        case SEA:
                            cellButton.setBackground(new Color(0, 120, 255)); // Blue for sea
                            break;
                        case FOREST:
                            cellButton.setBackground(new Color(34, 139, 34)); // Forest green
                            break;
                        default:
                            cellButton.setBackground(Color.WHITE);
                    }
                }

                cellButton.setText(String.valueOf(square.getLevel()));

                cellButton.setPreferredSize(new Dimension(80, 80));
                int finalRow = row;
                int finalCol = col;

                cellButton.addActionListener(e -> handleCellClick(finalRow, finalCol));
                gridPanel.add(cellButton);
            }
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }

    public Map<Point, Square> getSquareMap() {
        return squareMap;
    }

    public void updateSidePanelInfo() {
        String playerText = game.getCurrentPlayer() != null ? game.getCurrentPlayer().getName() : "None";
        String workerText = game.getCurrentPlayer().getSelectedWorker() != null ? "Worker " + game.getCurrentPlayer().getSelectedWorker().getID() : "None";
        String phaseText = game.getCurrentPhase() != null ? game.getCurrentPhase().name() : "SETUP";
        String actionText = phaseManager.getCurrentStep() != null ? phaseManager.getCurrentStep().name() : "None";
        
        currentPlayerLabel.setText("Current Player: " + playerText);
        selectedWorkerLabel.setText("Selected Worker: " + workerText);
        currentPhaseLabel.setText("Phase: " + phaseText);
        actionLabel.setText("Action: " + actionText);

        // Enable/disable undo button based on game state
        undoButton.setEnabled(game.getCurrentPhase() != Phase.SETUP && 
                            phaseManager.getCurrentStep() == Step.CHOOSE_ACTION &&
                            game.getCurrentPlayer().getSelectedWorker() != null);

        if (game.getCurrentPlayer() != null && game.getCurrentPlayer().getGodCard() != null) {
            String godImagePath = game.getCurrentPlayer().getGodCard().getImage();
            ImageIcon originalIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource(godImagePath)));
            
            int originalWidth = originalIcon.getIconWidth();
            int originalHeight = originalIcon.getIconHeight();
            
            double scale = Math.min(230.0 / originalWidth, 1.0);
            
            int scaledWidth = (int)(originalWidth * scale);
            int scaledHeight = (int)(originalHeight * scale);
            
            Image scaledImage = originalIcon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
            godCardImageLabel.setIcon(new ImageIcon(scaledImage));
            godCardImageLabel.setPreferredSize(new Dimension(scaledWidth, scaledHeight));
        } else {
            godCardImageLabel.setIcon(null);
        }
    }

    public void updateTimerDisplay() {
        for (Player player : game.getPlayers()) {
            JLabel timerLabel = playerTimerLabels.get(player);
            if (timerLabel != null) {
                timerLabel.setText(player.getName() + ": " + timerManager.getFormattedTime(player));
            }
        }
    }

    @Override
    public void onPhaseChanged(Phase newPhase) {
        updateSidePanelInfo();
    }

    @Override
    public void onPlayerChanged(Player newPlayer) {
        if (newPlayer != null) {
            timerManager.switchTimer(newPlayer);
        }
        turnManager.promptGodAbility(game);
        updateSidePanelInfo();
    }

    public void setPhaseManager(PhaseManager phaseManager) {
        this.phaseManager = phaseManager;
    }

    public void setTurnManager(TurnManager turnManager) {
        this.turnManager = turnManager;
    }

    public void setTimerManager(TimerManager timerManager) {
        this.timerManager = timerManager;
    }
}
