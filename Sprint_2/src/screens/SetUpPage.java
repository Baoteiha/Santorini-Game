package screens;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

public class SetUpPage extends JFrame {
    public SetUpPage() {
        this.setTitle("Santorini");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setSize(1280,800);
        ImageIcon image  = new ImageIcon(Objects.requireNonNull(getClass().getResource("/img/Santorini_logo.png")));
        this.setIconImage(image.getImage());
        this.getContentPane().setBackground(new Color(0XCAF0F8));
    }

    private void tick(){

    }
}
