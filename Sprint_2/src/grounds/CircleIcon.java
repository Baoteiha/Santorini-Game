package grounds;

import javax.swing.*;
import java.awt.*;

public class CircleIcon implements Icon {
    private final Color color;
    private final int size;

    public CircleIcon(Color color, int size) {
        this.color = color;
        this.size = size;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        g.setColor(color);
        g.fillOval(x + (getIconWidth() - size) / 2, y + (getIconHeight() - size) / 2, size, size);
    }

    @Override
    public int getIconWidth() {
        return 80; // match your button size
    }

    @Override
    public int getIconHeight() {
        return 80;
    }
}