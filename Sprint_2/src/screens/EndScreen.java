package screens;

import entities.Player;

import javax.swing.*;
import java.awt.*;
import java.util.TimerTask;
import java.util.Timer;

public class EndScreen extends JFrame {
    public EndScreen(Player winner) {
        setTitle("Game Over");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel winnerLabel = new JLabel("🎉 Winner: " + winner.getName() + " 🎉", SwingConstants.CENTER);
        winnerLabel.setFont(new Font("Serif", Font.BOLD, 24));
        add(winnerLabel, BorderLayout.CENTER);

        JLabel closingLabel = new JLabel("Closing in 3 seconds...", SwingConstants.CENTER);
        closingLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        add(closingLabel, BorderLayout.SOUTH);

        setVisible(true);

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.exit(0);
            }
        }, 3000);
    }
}
