package game;

import entities.Player;
import entities.Worker;
import screens.GameBoard;
import grounds.Square;
import grounds.Step;
import screens.EndScreen;

import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PhaseManager {
    private final GameBoard gameBoard;
    private final Set<Point> highlightMoves;
    private Phase currentPhase;
    private Step currentStep;

    public PhaseManager(GameBoard gameBoard) {
        this.gameBoard = gameBoard;
        this.highlightMoves = new HashSet<>();
        this.currentPhase = Phase.SETUP;
        this.currentStep = Step.SELECT_WORKER;
    }

    public boolean handlePhase(Game game, Square square) {
        switch (currentPhase) {
            case SETUP:
                return handleSetupPhase(game, square);
            case MOVE:
                return handleMovePhase(game, square);
            case BUILD:
                return handleBuildPhase(game, square);
            default:
                return false;
        }
    }

    private boolean handleSetupPhase(Game game, Square square) {
        Player currentPlayer = game.getCurrentPlayer();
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

    private boolean handleMovePhase(Game game, Square square) {
        Player currentPlayer = game.getCurrentPlayer();
        if (currentStep == Step.SELECT_WORKER) {
            if (square.getIsOccupied() && square.getWorker().getOwner() == currentPlayer) {
                currentPlayer.setSelectedWorker(square.getWorker());
                highlightMoves.clear();
                Square excludedSquare = currentPlayer.getGodCard().beforeMove(game, currentPlayer);
                List<Square> neighboringSquare = square.getNeighboringSquares(gameBoard);
                if (excludedSquare != null) {
                    neighboringSquare.remove(excludedSquare);
                }
                for (Square neighbor : neighboringSquare) {
                    if (currentPlayer.getSelectedWorker().canMoveTo(neighbor)) {
                        highlightMoves.add(new Point(neighbor.getX(), neighbor.getY()));
                    }
                }
                setCurrentStep(Step.CHOOSE_ACTION);
                gameBoard.updateSidePanelInfo();
                return false;
            }
        } else if (currentStep == Step.CHOOSE_ACTION) {
            if (highlightMoves.contains(new Point(square.getX(), square.getY()))) {
                Square oldSquare = currentPlayer.getSelectedWorker().getSquare();
                oldSquare.setWorker(null);
                currentPlayer.getSelectedWorker().moveTo(square);
                currentPlayer.setSelectedWorker(null);
                highlightMoves.clear();
                setCurrentStep(Step.SELECT_WORKER);
                gameBoard.updateSidePanelInfo();
                boolean flag = currentPlayer.getGodCard().afterMove(square, oldSquare);
                if (game.checkWinner(gameBoard)) {
                    EndScreen endScreen = new EndScreen(game.getWinner());
                    endScreen.setVisible(true);
                    gameBoard.dispose();
                }
                return flag;
            }
        }
        return false;
    }

    private boolean handleBuildPhase(Game game, Square square) {
        Player currentPlayer = game.getCurrentPlayer();
        if (currentStep == Step.SELECT_WORKER) {
            if (square.getIsOccupied() && square.getWorker().getOwner() == currentPlayer) {
                currentPlayer.setSelectedWorker(square.getWorker());
                highlightMoves.clear();
                Square excludedSquare = currentPlayer.getGodCard().beforeBuild(game, currentPlayer);
                List<Square> neighboringSquares = square.getNeighboringSquares(gameBoard);
                neighboringSquares.add(square);
                if (excludedSquare != null) {
                    neighboringSquares.remove(excludedSquare);
                }
                for (Square neighbor : neighboringSquares) {
                    if (currentPlayer.getSelectedWorker().canBuild(neighbor)) {
                        highlightMoves.add(new Point(neighbor.getX(), neighbor.getY()));
                    }
                }
                setCurrentStep(Step.CHOOSE_ACTION);
                gameBoard.updateSidePanelInfo();
                return false;
            }
        } else if (currentStep == Step.CHOOSE_ACTION) {
            if (!square.hasDome() && highlightMoves.contains(new Point(square.getX(), square.getY()))) {
                currentPlayer.getSelectedWorker().build(square);
                currentPlayer.setSelectedWorker(null);
                resetSelection(game);
                setCurrentStep(Step.SELECT_WORKER);
                gameBoard.updateSidePanelInfo();
                return currentPlayer.getGodCard().afterBuild(square);
            }
        }
        return false;
    }

    public Set<Point> getHighlightMoves() {
        return highlightMoves;
    }

    public void resetSelection(Game game) {
        game.getCurrentPlayer().setSelectedWorker(null);
        highlightMoves.clear();
    }

    public Phase getCurrentPhase() {
        return currentPhase;
    }

    public void setCurrentPhase(Phase currentPhase) {
        this.currentPhase = currentPhase;
    }

    public Step getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(Step currentStep) {
        this.currentStep = currentStep;
    }

    public void handleUndoSelection(Game game) {
        if (game.getCurrentPhase() != Phase.SETUP && 
            currentStep == Step.CHOOSE_ACTION) {
            resetSelection(game);
            setCurrentStep(Step.SELECT_WORKER);
            gameBoard.updateSidePanelInfo();
        }
    }
}


