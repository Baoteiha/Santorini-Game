package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Objects;

public class WelcomePage extends JFrame {
    private final ImageIcon image = new ImageIcon(Objects.requireNonNull(getClass().getResource("/img/Santorini_logo.png")));

    public WelcomePage(int width, int height) {
        setTitle("Santorini - Welcome");
        setSize(width, height);
        setConfig();
        addBackground();
        JButton button = new JButton("Start Game");
        button.setBounds((width - 200) / 2, height - 150, 200, 50);
        button.setFocusable(false);
        button.setBackground(Color.lightGray);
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
                ;
            }
        });
        add(button);
    }

    public void addBackground() {
        this.getContentPane().setBackground(new Color(0Xf8f3e9));
        JLabel welcomeLabel = new JLabel();
        welcomeLabel.setHorizontalTextPosition(JLabel.CENTER);
        welcomeLabel.setIcon(image);
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        welcomeLabel.setVerticalAlignment(JLabel.CENTER);
        welcomeLabel.setBounds(0, 0, getWidth(), getHeight());
        add(welcomeLabel);
    }

    public void setConfig() {
        this.setResizable(false);
        this.setIconImage(image.getImage());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
    }

}
