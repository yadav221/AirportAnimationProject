// Airplane.java
// Represents an airplane in the animation

import java.awt.*;

// Abstract class for airplane (Abstraction)
public abstract class Airplane {
    protected int x, y; // Position
    protected int speed; // Speed
    protected boolean takingOff; // Is airplane taking off
    protected Color color; // Airplane color

    // Constructor (Encapsulation)
    public Airplane(int x, int y, int speed, Color color) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.color = color;
        this.takingOff = false;
    }

    // Draw the airplane (Polymorphism)
    public abstract void draw(Graphics2D g2d);

    // Move the airplane
    public void move() {
        if (!takingOff) {
            x += speed; // Move on runway
            if (x > 500) { // Start takeoff
                takingOff = true;
            }
        } else {
            x += speed;
            y -= speed / 2; // Move up
        }
    }

    // Reset airplane position
    public void reset(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.takingOff = false;
    }

    // Set speed
    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
