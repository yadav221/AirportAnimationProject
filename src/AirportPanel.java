// AirportPanel.java
// Main panel for drawing airport and animation

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class AirportPanel extends JPanel {
    private List<Airplane> airplanes; // List of airplanes
    private Runway runway; // Runway object
    private javax.swing.Timer timer; // Animation timer
    private int speed; // Animation speed
    private boolean running; // Animation state

    // Constructor
    public AirportPanel() {
        setPreferredSize(new Dimension(900, 500));
        setBackground(new Color(135, 206, 250)); // Sky blue
        setDoubleBuffered(true);
        // Initialize objects
        runway = new Runway();
        airplanes = new ArrayList<>();
        // Add two airplanes (Inheritance)
        airplanes.add(new PassengerAirplane(50, 400, 2, Color.RED));
        airplanes.add(new CargoAirplane(120, 440, 2, Color.BLUE));
        speed = 2;
        running = false;
        // Timer for animation
        timer = new javax.swing.Timer(20, e -> animate());
    }

    // Start animation
    public void start() {
        running = true;
        timer.start();
    }

    // Stop animation
    public void stop() {
        running = false;
        timer.stop();
    }

    // Reset animation
    public void reset() {
        stop();
        airplanes.get(0).reset(50, 400);
        airplanes.get(1).reset(120, 440);
        repaint();
    }

    // Set speed
    public void setSpeed(int s) {
        this.speed = s;
        for (Airplane a : airplanes) {
            a.setSpeed(s);
        }
    }

    // Animation logic
    private void animate() {
        for (Airplane a : airplanes) {
            a.move();
        }
        repaint();
    }

    // Paint everything
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        // Enable anti-aliasing
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Draw background
        drawBackground(g2d);
        // Draw runway
        runway.draw(g2d, getWidth(), getHeight());
        // Draw airplanes
        for (Airplane a : airplanes) {
            a.draw(g2d);
        }
    }

    // Draw airport background
    private void drawBackground(Graphics2D g2d) {
        // Draw sun
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(700, 30, 80, 80);
        // Draw clouds
        g2d.setColor(Color.WHITE);
        g2d.fillOval(150, 60, 80, 40);
        g2d.fillOval(200, 40, 100, 50);
        g2d.fillOval(600, 100, 120, 60);
        // Draw control tower
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(50, 250, 40, 120);
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(40, 230, 60, 30);
        g2d.setColor(Color.CYAN);
        g2d.fillRect(55, 235, 30, 20);
    }
}
