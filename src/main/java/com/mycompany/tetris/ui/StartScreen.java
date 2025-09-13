package com.mycompany.tetris.ui;

import javax.swing.*;
import java.awt.*;


public class StartScreen extends JFrame {
    public StartScreen() {
        setTitle("Tetris – Start");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel bg = new JPanel(new GridBagLayout());
        bg.setBackground(new Color(40, 40, 90));
        add(bg);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel title = new JLabel("TETRIS");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 48f));
        title.setForeground(new Color(255, 215, 0));
        bg.add(title, gbc);

        JButton startBtn = new JButton("Start Game");
        startBtn.setPreferredSize(new Dimension(160, 40));
        gbc.gridy = 1;
        bg.add(startBtn, gbc);

        JButton settingsBtn = new JButton("Settings …");
        settingsBtn.setPreferredSize(new Dimension(160, 40));
        gbc.gridy = 2;
        bg.add(settingsBtn, gbc);

        startBtn.addActionListener(e -> {
            new TetrisFrame().setVisible(true);
            dispose();
        });
        settingsBtn.addActionListener(e -> new SettingsDialog(this).setVisible(true));

        setPreferredSize(new Dimension(600, 500));
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StartScreen().setVisible(true));
    }
}
