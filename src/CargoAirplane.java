// CargoAirplane.java
// Represents a cargo airplane (Inheritance)

import java.awt.*;

public class CargoAirplane extends Airplane {
    // Constructor
    public CargoAirplane(int x, int y, int speed, Color color) {
        super(x, y, speed, color);
    }

    // Draw cargo airplane (Polymorphism)
    @Override
    public void draw(Graphics2D g2d) {
        // Draw airplane body
        g2d.setColor(color);
        g2d.fillRect(x, y, 100, 24);
        // Draw airplane nose
        g2d.fillOval(x + 90, y, 24, 24);
        // Draw cargo door
        g2d.setColor(Color.ORANGE);
        g2d.fillRect(x + 10, y + 8, 18, 8);
        // Draw wings
        g2d.setColor(Color.GRAY);
        g2d.fillRect(x + 30, y + 18, 40, 8);
        g2d.fillRect(x + 50, y - 10, 40, 8);
        // Draw tail
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(x, y - 12, 12, 24);
    }
}
