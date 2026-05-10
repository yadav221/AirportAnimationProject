// Main.java
// Entry point for Airport Runway Animation System

import javax.swing.*;

public class Main {
    // Main method to start the application
    public static void main(String[] args) {
        // Set the look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Create and show the main window (JFrame)
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Airport Runway Animation System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setResizable(false);
            // Create airport panel and control panel
            AirportPanel airportPanel = new AirportPanel();
            ControlPanel controlPanel = new ControlPanel(airportPanel);
            // Add panels to frame
            frame.add(airportPanel);
            frame.add(controlPanel, "South");
            frame.setVisible(true);
        });
    }
}
