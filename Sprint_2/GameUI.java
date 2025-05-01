package Sprint2;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;



public class GameUI extends JFrame {
    private Game game;
    private JButton[][] boardButtons;
    private Cell selectedCell = null;
    private Worker selectedWorker = null;
    private final int SIZE = 5;
    private enum Phase {
        PLACE_WORKERS,
        SELECT_WORKER,
        MOVE,
        BUILD
    }
    private Phase currentPhase = Phase.PLACE_WORKERS;
    private int placedWorkers = 0; // Count how many workers have been placed


    public GameUI() {
        super("Santorini Board Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLayout(new BorderLayout());

        game = createGame();
        boardButtons = new JButton[SIZE][SIZE];

        JPanel boardPanel = new JPanel(new GridLayout(SIZE, SIZE));
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                JButton btn = new JButton();
                btn.setFont(new Font("Arial", Font.BOLD, 12));
                final int x = i;
                final int y = j;
                btn.addActionListener(e -> handleCellClick(x, y));
                boardButtons[i][j] = btn;
                boardPanel.add(btn);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
        updateBoard();
        setVisible(true);
    }

    private List<GodCard> getAvailableGodCards() {
        List<GodCard> gods = new ArrayList<>();
        gods.add(new GodCard("Artemis", "Move twice but not back to initial space", new ArtemisAbility()));
        gods.add(new GodCard("Demeter", "Build twice but not on the same space", new DemeterAbility()));
        // Add more GodCards here as needed
        return gods;
    }

    private Game createGame() {
        Player p1 = new Player("Player 1");
        Player p2 = new Player("Player 2");

         List<GodCard> availableGods = getAvailableGodCards();
        Collections.shuffle(availableGods);

        Game game = new Game(p1, p2, SIZE);
        GameBoard board = game.getBoard();

        p1.assignGodCard(availableGods.get(0));
        p2.assignGodCard(availableGods.get(1));

        System.out.println(p1.getName() + " is " + p1.getGodCard().getName());
        System.out.println(p2.getName() + " is " + p2.getGodCard().getName());

        return game;
    }



    private void handleCellClick(int x, int y) {
        Cell clicked = game.getBoard().getCell(x, y);
    
        switch (currentPhase) {
            case PLACE_WORKERS:
                if (!clicked.isOccupied()) {
                    Player currentPlayer = game.getCurrentPlayer();
                    Worker worker = new Worker(currentPlayer, clicked);
                    clicked.setWorker(worker);
                    currentPlayer.addWorker(worker);
                    placedWorkers++;
    
                    if (placedWorkers == 4) {
                        currentPhase = Phase.SELECT_WORKER;
                        System.out.println("All workers placed. Start the game.");
                    } else if (placedWorkers % 2 == 0) {
                        game.nextTurn(); // After each player places one worker
                    }
    
                    updateBoard();
                }
                break;
    
            // Existing game flow...
            case SELECT_WORKER:
            case MOVE:
            case BUILD:
                // Your original logic from before
                handleGamePhases(clicked);
                break;
        }
    }
    
    private void handleGamePhases(Cell clicked) {
        Player currentPlayer = game.getCurrentPlayer();
        IGodAbility ability = currentPlayer.getGodCard().getAbility();
    
        switch (currentPhase) {
            case SELECT_WORKER:
                if (clicked.isOccupied() && clicked.getWorker().getOwner() == currentPlayer) {
                    selectedWorker = clicked.getWorker();
                    selectedCell = clicked;
                    currentPhase = Phase.MOVE;
                }
                break;
    
            case MOVE:
                if (!clicked.isOccupied() && selectedWorker.canMoveTo(clicked) && ability.beforeMove(selectedWorker, clicked)) {
                    ability.afterMove(selectedWorker, clicked);
                    selectedWorker.moveTo(clicked);
                    
    
                    if (game.checkWinner(selectedWorker)) {
                        JOptionPane.showMessageDialog(this, currentPlayer.getName() + " wins!");
                        System.exit(0);
                    }
    
                    // Allow second Artemis move
                    if (currentPlayer.getGodCard().getName().equals("Artemis") && !clicked.equals(selectedCell) && !ability.isSecondAvailable() ) {
                        int confirm = JOptionPane.showConfirmDialog(this, "Artemis: Move again?", "Special Ability", JOptionPane.YES_NO_OPTION);
                        if (confirm == JOptionPane.YES_OPTION) {
                            currentPhase = Phase.MOVE;
                            updateBoard();
                            return;
                        }
                    }
                    else{
                        ability.onTurnEnd();
                    }
    
                    selectedCell = clicked;
                    currentPhase = Phase.BUILD;
                } else {
                    currentPhase = Phase.MOVE;
                    return;
                }
                break;
    
            case BUILD:
                if (isAdjacent(selectedCell, clicked) && clicked.canBuild() && ability.beforeBuild(currentPlayer, clicked)) {
                    clicked.buildLevel();
                    ability.afterBuild(currentPlayer, clicked);

                    if (currentPlayer.getGodCard().getName().equals("Demeter") && !clicked.equals(selectedCell) && !ability.isSecondAvailable() ) {
                        int confirm = JOptionPane.showConfirmDialog(this, "Demeter: Build again?", "Special Ability", JOptionPane.YES_NO_OPTION);
                        if (confirm == JOptionPane.YES_OPTION) {
                            currentPhase = Phase.BUILD;
                            updateBoard();
                            return;
                        }
                    }
                    else{
                        ability.onTurnEnd();
                    }

                    
                    game.nextTurn();
                    resetTurn();
                } else {
                    currentPhase = Phase.BUILD;
                    return;
                }
                break;
        }
        
        updateBoard();
    }
    

    private void resetTurn() {
        selectedWorker = null;
        selectedCell = null;
        currentPhase = Phase.SELECT_WORKER;
    }
    

    private boolean isAdjacent(Cell a, Cell b) {
        int dx = Math.abs(a.getX() - b.getX());
        int dy = Math.abs(a.getY() - b.getY());
        return dx <= 1 && dy <= 1 && !(dx == 0 && dy == 0);
    }

    private void updateBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                Cell c = game.getBoard().getCell(i, j);
                String text = c.getLevel() + (c.hasDome() ? "D" : "");
                if (c.isOccupied()) {
                    text += " [" + c.getWorker().getOwner().getName().charAt(7) + "]";
                }
                boardButtons[i][j].setText(text);
            }
        }
        setTitle("Santorini - " + game.getCurrentPlayer().getName() + "'s Turn");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameUI::new);
    }

    private void endTurn() {
        game.nextTurn();
        resetTurn();
        System.out.println("Turn passed.");
    }

    
}

