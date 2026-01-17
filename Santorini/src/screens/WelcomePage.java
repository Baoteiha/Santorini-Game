package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class WelcomePage extends JFrame {
    public WelcomePage(int width, int height) {
        setTitle("Santorini - Welcome");
        setSize(width, height);
        setConfig();
        addBackground();

        // Add logo
        ImageIcon originalIcon = new ImageIcon(Objects.requireNonNull(getClass().getResource("/main/resources/img/Santorini_logo.png")));
        int originalWidth = originalIcon.getIconWidth();
        int originalHeight = originalIcon.getIconHeight();
        
        int maxWidth = (int)(width * 0.7);
        int maxHeight = (int)(height * 0.6);
        
        double scale = Math.min(
            (double)maxWidth / originalWidth,
            (double)maxHeight / originalHeight
        );
        
        int scaledWidth = (int)(originalWidth * scale);
        int scaledHeight = (int)(originalHeight * scale);
        
        Image scaledImage = originalIcon.getImage().getScaledInstance(scaledWidth, scaledHeight, Image.SCALE_SMOOTH);
        ImageIcon scaledLogo = new ImageIcon(scaledImage);
        
        JLabel logoLabel = new JLabel(scaledLogo);
        logoLabel.setBounds(
            (width - scaledWidth) / 2,
            (int)(height * 0.1),
            scaledWidth,
            scaledHeight
        );
        add(logoLabel);

        int buttonWidth = (int)(width * 0.3);
        int buttonHeight = (int)(height * 0.08);
        int buttonY = (int)(height * 0.8);

        JButton button = new JButton("Start Game");
        button.setBounds((width - buttonWidth) / 2, buttonY, buttonWidth, buttonHeight);
        button.setFocusable(false);
        button.setBackground(new Color(0x4A90E2));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, (int)(buttonHeight * 0.4)));
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setVerticalTextPosition(JButton.CENTER);
        button.setHorizontalTextPosition(JButton.CENTER);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == button) {
                    dispose();
                    SetUpPage setUpPage = new SetUpPage(width, height);
                    setUpPage.setVisible(true);
                }
            }
        });
        add(button);
    }

    public void addBackground() {
        this.getContentPane().setBackground(new Color(0Xf8f3e9));
        JLabel welcomeLabel = new JLabel();
        welcomeLabel.setHorizontalTextPosition(JLabel.CENTER);
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        welcomeLabel.setVerticalAlignment(JLabel.CENTER);
        welcomeLabel.setBounds(0, 0, getWidth(), getHeight());
        add(welcomeLabel);
    }

    public void setConfig() {
        this.setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
    }
}
