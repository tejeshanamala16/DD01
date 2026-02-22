package org.examples;

import javax.swing.*;

public class MovingCarAnimation extends JComponent {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Moving Car Animation");
            frame.setSize(450, 150);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            CarComponent component = new CarComponent();
            frame.add(component);
            frame.setVisible(true);

            Timer timer = new Timer(100, e -> {
                component.moveCar(5, 0);
            });
            timer.start();
        });
    }
}

