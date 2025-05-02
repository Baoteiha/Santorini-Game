package screens;

import game.Game;
import grounds.BoardConfiguration;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class SetUpPage extends JFrame {
    public SetUpPage(int width, int height) {
        this.setTitle("Santorini");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(width,height);
        ImageIcon image  = new ImageIcon(Objects.requireNonNull(getClass().getResource("/img/Santorini_logo.png")));
        this.setIconImage(image.getImage());
        this.setLayout(new BorderLayout());

        // NORTH PANEL
        JPanel northPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        northPanel.setBackground(new Color(0xF7F2E8));
        northPanel.setPreferredSize(new Dimension(1280, 100));

        // Create the label and add it to the northPanel
        JLabel label = new JLabel("Santorini", SwingConstants.CENTER);
        Font customFont = new Font("Serif", Font.BOLD, 30);
        label.setFont(customFont);
        label.setForeground(new Color(0x009BF5));

        northPanel.add(label);

        JPanel southPanel = new JPanel();
        southPanel.setBackground(new Color(0XF7F2E8));
        southPanel.setPreferredSize(new Dimension(1280, 100));

        JPanel westPanel = new JPanel();
        westPanel.setBackground(new Color(0XF7F2E8));
        westPanel.setPreferredSize(new Dimension(150, 800));

        JPanel eastPanel = new JPanel();
        eastPanel.setBackground(new Color(0XF7F2E8));
        eastPanel.setPreferredSize(new Dimension(150, 800));

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(0xBCDFCD));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        JLabel setupLabel = new JLabel("Set Up", SwingConstants.CENTER);
        setupLabel.setFont(new Font("Serif", Font.BOLD, 24));
        setupLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel playerLabel = new JLabel("Select number of players:");
        playerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] playerOptions = {"2 Players", "3 Players", "4 Players"};
        JComboBox<String> playerDropdown = new JComboBox<>(playerOptions);
        playerDropdown.setMaximumSize(new Dimension(200, 30));
        playerDropdown.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Grid selection dropdown
        JLabel gridLabel = new JLabel("Select board grid:");
        gridLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JComboBox<BoardConfiguration> gridDropdown = new JComboBox<>(BoardConfiguration.values());
        gridDropdown.setMaximumSize(new Dimension(200, 30));
        gridDropdown.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton startButton = new JButton("Start Game");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.setMaximumSize(new Dimension(200, 40));

        startButton.addActionListener(e -> {
            String selectedPlayers = (String) playerDropdown.getSelectedItem();
            BoardConfiguration selectedConfig = (BoardConfiguration) gridDropdown.getSelectedItem();

            int numPlayers = switch (selectedPlayers) {
                case "2 Players" -> 2;
                case "3 Players" -> 3;
                case "4 Players" -> 4;
                default -> 2;
            };
            // Create and show the game board
            Game game = new Game(numPlayers, selectedConfig);
            // Optionally, close the setup window
            this.dispose();
        });


        // Add components to center panel
        centerPanel.add(setupLabel);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(playerLabel);
        centerPanel.add(playerDropdown);
        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(gridLabel);
        centerPanel.add(gridDropdown);
        centerPanel.add(Box.createVerticalStrut(500));
        centerPanel.add(startButton);

        add(northPanel, BorderLayout.NORTH);
        add(southPanel, BorderLayout.SOUTH);
        add(westPanel, BorderLayout.WEST);
        add(eastPanel, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);


    }
}
