package org.examples;
import javax.swing.*;
import java.awt.*;

class CarComponent extends JComponent {
    private int x = 10;
    private final int y = 40;
    private final int CAR_WIDTH = 60;
    private final int CAR_HEIGHT = 30;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Enable anti-aliasing
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Draw road
        g2.setColor(Color.GRAY);
        g2.fillRect(0, y + CAR_HEIGHT, getWidth(), 20);

        // Draw car body
        g2.setColor(Color.RED);
        g2.fillRect(x, y, CAR_WIDTH, CAR_HEIGHT / 2);
        g2.fillRect(x + 10, y - (CAR_HEIGHT / 2), CAR_WIDTH - 20, CAR_HEIGHT / 2);

        // Draw wheels
        g2.setColor(Color.BLACK);
        g2.fillOval(x + 10, y + (CAR_HEIGHT / 2), 15, 15);
        g2.fillOval(x + 35, y + (CAR_HEIGHT / 2), 15, 15);
    }

    public void moveCar(int dx, int dy) {
        if (x + dx + CAR_WIDTH <= getWidth()) {
            x += dx;
        } else {
            x = -CAR_WIDTH; // wrap-around
        }
        repaint();
    }
}
