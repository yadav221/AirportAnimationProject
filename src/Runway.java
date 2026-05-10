// Runway.java
// Represents the runway in the animation

import java.awt.*;

public class Runway {
    // Draw the runway
    public void draw(Graphics2D g2d, int width, int height) {
        // Draw grass
        g2d.setColor(new Color(34, 139, 34));
        g2d.fillRect(0, height - 120, width, 120);
        // Draw runway
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(0, height - 80, width, 60);
        // Draw runway lines
        g2d.setColor(Color.WHITE);
        for (int i = 0; i < width; i += 80) {
            g2d.fillRect(i, height - 50, 40, 5);
        }
    }
}
