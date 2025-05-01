package Sprint2;


public class Game {
    private Player player1, player2;
    private Player currentPlayer;
    private GameBoard board;
    private Player winner;
    private int turnCount;

    public Game(Player p1, Player p2, int boardSize) {
        this.player1 = p1;
        this.player2 = p2;
        this.board = new GameBoard(boardSize);
        this.currentPlayer = p1;
        this.turnCount = 0;
    }

    public void startGame() {
        // Randomly assign workers and God cards
        // Simplified for now
        System.out.println("Game started!");
    }



    public void nextTurn() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
        turnCount++;
    }

    public boolean checkWinner(Worker worker) {
        Cell pos = worker.getCurrentCell();
        if (pos.getLevel() == 3) {
            winner = worker.getOwner();
            return true;
        }
        return false;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameBoard getBoard() {
        return board;
    }

    public Player getWinner() {
        return winner;
    }
}

