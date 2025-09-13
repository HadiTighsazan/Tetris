package com.mycompany.tetris.ui;

import com.mycompany.tetris.confing.*;
import com.mycompany.tetris.service.GameEngine;
import com.mycompany.tetris.service.GameEngineImpl;

import javax.swing.*;
import java.awt.*;

public class TetrisFrame extends JFrame {
    private final GameEngine engine;
    private final GamePanel gamePanel;
    private final ControlPanel controlPanel;
    private final Timer timer;

    public TetrisFrame() {
        ConfigData cfg = ConfigurationManager.getInstance().getConfig();
        int windowW = cfg.getWindow().getWidth();
        int windowH = cfg.getWindow().getHeight();
        int cols    = cfg.getCols();
        int rows    = cfg.getRows();

        setTitle("Clean Tetris");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        JMenuBar bar = new JMenuBar();
        JMenu options = new JMenu("Options");
        JMenuItem settingsItm = new JMenuItem("Settings …");
        settingsItm.addActionListener(e -> new SettingsDialog(this).setVisible(true));
        options.add(settingsItm);
        bar.add(options);
        setJMenuBar(bar);


        this.engine = new GameEngineImpl();

        int placeholderSize = 10;
        this.gamePanel = new GamePanel(engine, placeholderSize);
        this.controlPanel = new ControlPanel(engine, this::onStart, this::onPauseResume);
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);

        this.timer = new Timer(cfg.getSpeed(), null);
        this.timer.addActionListener(e -> {
            engine.tick();
            controlPanel.updateScore();
            gamePanel.repaint();
            if (engine.isGameOver()) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + engine.getScore());
            }
        });


        pack();

        int overheadVert = getInsets().top + getInsets().bottom + getJMenuBar().getHeight();
        int controlWidth = controlPanel.getPreferredSize().width;
        int boardAvailHeight = windowH - overheadVert;
        int boardAvailWidth  = windowW - controlWidth - getInsets().left - getInsets().right;
        int finalCellSize = Math.min(boardAvailWidth / cols, boardAvailHeight / rows);
        if (finalCellSize <= 0) finalCellSize = placeholderSize;
        gamePanel.setCellSize(finalCellSize);

        pack();
        setSize(windowW, windowH);
        setLocationRelativeTo(null);
    }

    private void onStart() {
        engine.start();
        controlPanel.updateScore();
        gamePanel.requestFocusInWindow();
        timer.setDelay(ConfigurationManager.getInstance().getConfig().getSpeed());
        timer.start();
    }

    private void onPauseResume() {
        if (timer.isRunning()) timer.stop();
        else timer.start();
        gamePanel.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TetrisFrame().setVisible(true));
    }
}
