package grounds;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class GameBoard extends JFrame {
    private Map<Point, Square> squareMap;
    private BoardConfiguration boardConfiguration;
    private JPanel gridPanel;


    public GameBoard(BoardConfiguration boardConfiguration) {
        this.boardConfiguration = boardConfiguration;
        setTitle("Santorini Game Board");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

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

        JPanel sidePanel = new JPanel();
        sidePanel.setPreferredSize(new Dimension(250, 800));
        sidePanel.setLayout(new BoxLayout(sidePanel, BoxLayout.Y_AXIS));
        sidePanel.setBackground(new Color(0xDDEEFF));

        JLabel infoLabel = new JLabel("Game Info");
        infoLabel.setFont(new Font("Serif", Font.BOLD, 20));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        sidePanel.add(infoLabel);

        add(gridPanel, BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);
        setVisible(true);
    }

    private void handleCellClick(int row, int col) {
        Square clickedSquare = squareMap.get(new Point(row, col));
        if (clickedSquare != null) {
            System.out.println("Clicked: " + clickedSquare.getName());
            List<Square> neighbors = clickedSquare.getNeighboringSquares(row, col,this);
            System.out.println("Neighbors:");
            for (Square neighbor : neighbors) {
                System.out.println("- " + neighbor.getName());
            }
        }
    }

    public void drawBoard() {
        gridPanel.removeAll();
        for (int row = 0; row < boardConfiguration.getValue(); row++) {
            for (int col = 0; col < boardConfiguration.getValue(); col++) {
                Square square = squareMap.get(new Point(row, col));
                JButton cellButton = new JButton();

                if (square.getIsOccupied()) {
                    cellButton.setBackground(Color.LIGHT_GRAY);
                } else if (square.hasDome()) {
                    cellButton.setBackground(Color.DARK_GRAY);
                } else {
                    cellButton.setBackground(Color.WHITE);
                }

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
}
