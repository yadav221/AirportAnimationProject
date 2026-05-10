// ControlPanel.java
// Panel for user controls (buttons)

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ControlPanel extends JPanel {
    private JButton startBtn, stopBtn, resetBtn;
    private JComboBox<String> speedBox;
    private AirportPanel airportPanel;

    // Constructor
    public ControlPanel(AirportPanel airportPanel) {
        this.airportPanel = airportPanel;
        setBackground(Color.GRAY);
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        // Start button
        startBtn = new JButton("Start");
        startBtn.addActionListener(e -> airportPanel.start());
        add(startBtn);
        // Stop button
        stopBtn = new JButton("Stop");
        stopBtn.addActionListener(e -> airportPanel.stop());
        add(stopBtn);
        // Reset button
        resetBtn = new JButton("Reset");
        resetBtn.addActionListener(e -> airportPanel.reset());
        add(resetBtn);
        // Speed control
        speedBox = new JComboBox<>(new String[]{"Slow", "Medium", "Fast"});
        speedBox.setSelectedIndex(1);
        speedBox.addActionListener(e -> {
            int speed = 2;
            if (speedBox.getSelectedIndex() == 0) speed = 1;
            else if (speedBox.getSelectedIndex() == 2) speed = 4;
            airportPanel.setSpeed(speed);
        });
        add(new JLabel("Speed:"));
        add(speedBox);
    }
}
