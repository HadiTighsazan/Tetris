package com.mycompany.tetris.ui;

import com.mycompany.tetris.service.GameEngine;

import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {
    private final JLabel scoreLabel;
    private final GameEngine engine;

    public ControlPanel(GameEngine engine, Runnable onStart, Runnable onPause) {
        this.engine = engine;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setBackground(Color.DARK_GRAY);

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(scoreLabel.getFont().deriveFont(Font.BOLD, 16f));
        add(scoreLabel);
        add(Box.createVerticalStrut(20));

        JButton startButton = new JButton("Start");
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        startButton.addActionListener(e -> onStart.run());
        add(startButton);
        add(Box.createVerticalStrut(10));

        JButton pauseButton = new JButton("Pause/Resume");
        pauseButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        pauseButton.addActionListener(e -> onPause.run());
        add(pauseButton);
    }

    public void updateScore() {
        scoreLabel.setText("Score: " + engine.getScore());
    }
}
