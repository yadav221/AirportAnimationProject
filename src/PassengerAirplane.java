// PassengerAirplane.java
// Represents a passenger airplane (Inheritance)

import java.awt.*;

public class PassengerAirplane extends Airplane {
    // Constructor
    public PassengerAirplane(int x, int y, int speed, Color color) {
        super(x, y, speed, color);
    }

    // Draw passenger airplane (Polymorphism)
    @Override
    public void draw(Graphics2D g2d) {
        // Draw airplane body
        g2d.setColor(color);
        g2d.fillRect(x, y, 80, 20);
        // Draw airplane nose
        g2d.fillOval(x + 70, y, 20, 20);
        // Draw windows
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < 4; i++) {
            g2d.fillOval(x + 15 + i * 15, y + 5, 8, 8);
        }
        // Draw wings
        g2d.setColor(Color.GRAY);
        g2d.fillRect(x + 20, y + 15, 30, 8);
        g2d.fillRect(x + 40, y - 8, 30, 8);
        // Draw tail
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(x, y - 10, 10, 20);
    }
}
