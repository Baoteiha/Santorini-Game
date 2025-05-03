package grounds;

import entities.Player;
import entities.Worker;
import game.Game;
import game.Phase;
import screens.EndScreen;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class GameBoard extends JFrame implements Game.onEventChangeListener {
    private Map<Point, Square> squareMap;
    private BoardConfiguration boardConfiguration;
    private JPanel gridPanel;
    private Set<Point> highlightMoves = new HashSet<>();
    private Phase currentPhase;
    private Player currentPlayer;
    private Step currentStep;
    private Worker selectedWorker;
    private JLabel infoLabel;
    private JLabel currentPlayerLabel;
    private JLabel selectedWorkerLabel;
    private JLabel currentPhaseLabel;
    private JLabel actionLabel;
    private Game game;
    private JLabel godCardImageLabel;


    public GameBoard(BoardConfiguration boardConfiguration, Game game) {
        this.boardConfiguration = boardConfiguration;
        setTitle("Santorini Game Board");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        this.game = game;

        squareMap = new HashMap<>();
        gridPanel = new JPanel(new GridLayout(boardConfiguration.getValue(), boardConfiguration.getValue()));
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                Square square = new Square(row, col);
                squareMap.put(new Point(row, col), square);
                JButton cellButton = new JButton();
                cellButton.setBackground(Color.WHITE);
                cellButton.setPreferredSize(new Dimension(80, 80));
                int finalRow = row;
                int finalCol = col;
                cellButton.addActionListener(e -> handleCellClick(finalRow, finalCol));

                gridPanel.add(cellButton);
            }
        }
        this.currentStep = Step.SELECT_WORKER;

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


        Font labelFont = new Font("Serif", Font.BOLD, 16);
        for (JLabel label : Arrays.asList(infoLabel, currentPlayerLabel, selectedWorkerLabel, currentPhaseLabel, actionLabel, godCardImageLabel)) {
            label.setFont(labelFont);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            sidePanel.add(label);
        }

        add(gridPanel, BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);
        setVisible(true);
    }

    private void handleCellClick(int row, int col) {
        Square clickedSquare = squareMap.get(new Point(row, col));
        if (clickedSquare == null) return;
        boolean actionComplete = false;

        if (currentPhase == Phase.SETUP) {
            actionComplete = handleSetupPhase(clickedSquare);
        } else if (currentPhase == Phase.MOVE) {
            System.out.println("Move phase");
            actionComplete = handleMovePhase(clickedSquare);
        } else if (currentPhase == Phase.BUILD) {
            actionComplete = handleBuildPhase(clickedSquare);
        }

        drawBoard();

        if (actionComplete) {
            System.out.println(actionComplete);
            game.onPlayerActionComplete();
        }
    }

    private boolean handleSetupPhase(Square square) {
        System.out.println(currentPlayer);
        int placedWorkersCount = 0;
        for (Worker worker : currentPlayer.getWorkers()) {
            if (!square.getIsOccupied() && worker.getSquare() == null) {
                worker.moveTo(square);
                placedWorkersCount++;
            } else if (worker.getSquare() != null) {
                placedWorkersCount++;
            }
        }

        return placedWorkersCount == currentPlayer.getWorkers().size();
    }

    private boolean handleMovePhase(Square square) {
        if (currentStep == Step.SELECT_WORKER) {
            if (square.getIsOccupied() && square.getWorker().getOwner() == currentPlayer) {
                selectedWorker = square.getWorker();
                updateSidePanelInfo();
                highlightMoves.clear();
                Square excludedSquare = currentPlayer.getGodCard().beforeMove(game, currentPlayer);
                List<Square> neighboringSquare = square.getNeighboringSquares(this);
                if (excludedSquare != null) {
                    neighboringSquare.remove(excludedSquare);
                }
                for (Square neighbor : neighboringSquare) {
                    if (selectedWorker.canMoveTo(neighbor)) {
                        highlightMoves.add(new Point(neighbor.getX(), neighbor.getY()));
                    }
                }
                currentStep = Step.CHOOSE_ACTION;
                return false;
            }
        } else if (currentStep == Step.CHOOSE_ACTION) {
            if (highlightMoves.contains(new Point(square.getX(), square.getY()))) {
                Square oldSquare = selectedWorker.getSquare();
                oldSquare.setWorker(null);
                selectedWorker.moveTo(square);
                selectedWorker = null;
                highlightMoves.clear();
                currentStep = Step.SELECT_WORKER;
                if (game.checkWinner(this) || currentPlayer.getGodCard().onWinCheck(game, currentPlayer)) {
                    EndScreen endScreen = new EndScreen(this.currentPlayer);
                    endScreen.setVisible(true);
                    dispose();
                }
                return currentPlayer.getGodCard().afterMove(oldSquare);
            }
        }
        return false;
    }

    private boolean handleBuildPhase(Square square) {
        if (currentStep == Step.SELECT_WORKER) {
            if (square.getIsOccupied() && square.getWorker().getOwner() == currentPlayer) {
                selectedWorker = square.getWorker();
                updateSidePanelInfo();
                highlightMoves.clear();
                Square excludedSquare = currentPlayer.getGodCard().beforeBuild(game, currentPlayer);
                List<Square> neighboringSquares = square.getNeighboringSquares(this);

                if (excludedSquare != null) {
                    neighboringSquares.remove(excludedSquare);
                }
                for (Square neighbor : neighboringSquares) {
                    if (selectedWorker.canBuild(neighbor)) {
                        highlightMoves.add(new Point(neighbor.getX(), neighbor.getY()));
                    }
                }
                currentStep = Step.CHOOSE_ACTION;
                return false;
            }
        } else if (currentStep == Step.CHOOSE_ACTION) {
            if (!square.hasDome() && highlightMoves.contains(new Point(square.getX(), square.getY()))) {
                selectedWorker.build(square);
                selectedWorker = null;
                highlightMoves.clear();
                currentStep = Step.SELECT_WORKER;
                return currentPlayer.getGodCard().afterBuild(square);
            }
        }
        return false;
    }


    public void drawBoard() {
        gridPanel.removeAll();
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                Square square = squareMap.get(new Point(row, col));
                JButton cellButton = new JButton();

                if (highlightMoves.contains(new Point(row, col))) {
                    cellButton.setBackground(Color.GREEN);
                } else if (square.getIsOccupied()) {
                    cellButton.setIcon(new ImageIcon(Objects.requireNonNull(getClass().getResource(square.getWorker().getImage()))));
                    cellButton.setBackground(Color.WHITE);
                } else if (square.hasDome()) {
                    cellButton.setBackground(Color.DARK_GRAY);
                } else {
                    cellButton.setBackground(Color.WHITE);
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
        String playerText = currentPlayer != null ? currentPlayer.getName() : "None";
        String workerText = selectedWorker != null ? "Worker " + selectedWorker.getID() : "None";
        String phaseText = currentPhase != null ? currentPhase.name() : "SETUP";
        String actionText = currentStep != null ? currentStep.name() : "None";

        currentPlayerLabel.setText("Current Player: " + playerText);
        selectedWorkerLabel.setText("Selected Worker: " + workerText);
        currentPhaseLabel.setText("Phase: " + phaseText);
        actionLabel.setText("Action: " + actionText);

        if (currentPlayer != null && currentPlayer.getGodCard() != null) {
            ImageIcon godIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource(currentPlayer.getGodCard().getImage())));
            Image scaledImage = godIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(scaledImage);

            godCardImageLabel.setIcon(resizedIcon);
            godCardImageLabel.setText(null);
        } else {
            godCardImageLabel.setIcon(null);
            godCardImageLabel.setText("No GodCard");
        }
    }

    @Override
    public void onPhaseChanged(Phase newPhase) {
        this.currentPhase = newPhase;
        updateSidePanelInfo();
    }

    @Override
    public void onPlayerChanged(Player newPlayer) {
        this.currentPlayer = newPlayer;
        if (currentPhase != Phase.SETUP) {
            currentPlayer.getGodCard().setUsing(promptUseGodAbility(currentPlayer.getGodCard().getName()));
        }
        updateSidePanelInfo();

    }

    private boolean promptUseGodAbility(String abilityName) {
        int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to use your " + abilityName + " ability?",
                "God Power Activation",
                JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }
}
