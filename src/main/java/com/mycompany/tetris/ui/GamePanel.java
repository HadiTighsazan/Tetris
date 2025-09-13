package com.mycompany.tetris.ui;

import com.mycompany.tetris.confing.*;
import com.mycompany.tetris.model.Point;
import com.mycompany.tetris.model.Tetromino;
import com.mycompany.tetris.service.GameEngine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


public class GamePanel extends JPanel {
    private final GameEngine engine;
    private int cellSize;
    private final int cols;
    private final int rows;

    public GamePanel(GameEngine engine, int initialCellSize) {
        this.engine = engine;
        this.cellSize = initialCellSize;
        ConfigData cfg = ConfigurationManager.getInstance().getConfig();
        this.cols = cfg.getCols();
        this.rows = cfg.getRows();
        recalcPreferred();
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> engine.moveLeft();
                    case KeyEvent.VK_RIGHT -> engine.moveRight();
                    case KeyEvent.VK_UP -> engine.rotate();
                    case KeyEvent.VK_DOWN -> engine.tick();
                }
                repaint();
            }
        });
    }


    public void setCellSize(int newSize) {
        if (newSize != cellSize && newSize > 4) {
            this.cellSize = newSize;
            recalcPreferred();
            revalidate();
            repaint();
        }
    }

    private void recalcPreferred() {
        setPreferredSize(new Dimension(cols * cellSize, rows * cellSize));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        boolean[][] board = engine.getBoardCells();
        g.setColor(Color.GREEN);
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                if (board[y][x]) {
                    g.fill3DRect(x * cellSize, y * cellSize, cellSize - 1, cellSize - 1, true);
                }
            }
        }
        Tetromino cur = engine.getCurrentPiece();
        if (cur != null) {
            g.setColor(Color.MAGENTA);
            for (Point p : cur.getCurrentState()) {
                int px = (cur.getPosition().getX() + p.getX()) * cellSize;
                int py = (cur.getPosition().getY() + p.getY()) * cellSize;
                g.fill3DRect(px, py, cellSize - 1, cellSize - 1, true);
            }
        }
        g.setColor(Color.DARK_GRAY);
        for (int x = 0; x <= cols; x++)
            g.drawLine(x * cellSize, 0, x * cellSize, rows * cellSize);
        for (int y = 0; y <= rows; y++)
            g.drawLine(0, y * cellSize, cols * cellSize, y * cellSize);
    }
}
