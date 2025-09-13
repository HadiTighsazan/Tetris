package com.mycompany.tetris.model;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Board {
    private final int rows, cols;
    private final boolean[][] cells;
    public Board(int rows, int cols) { this.rows = rows; this.cols = cols; cells = new boolean[rows][cols]; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public boolean canPlace(Tetromino t) {
        for (Point p : t.getCurrentState()) {
            int x = t.getPosition().getX() + p.getX();
            int y = t.getPosition().getY() + p.getY();
            if (x < 0 || x >= cols || y < 0 || y >= rows || cells[y][x]) return false;
        }
        return true;
    }

    public void place(Tetromino t) {
        for (Point p : t.getCurrentState()) {
            int x = t.getPosition().getX() + p.getX();
            int y = t.getPosition().getY() + p.getY();
            cells[y][x] = true;
        }
    }

    public int clearFullLines() {
        int cleared = 0;
        for (int r = rows - 1; r >= 0; r--) {
            int row = r;
            boolean full = IntStream.range(0, cols)
                    .allMatch(c -> cells[row][c]);
            if (full) {
                cleared++;
                for (int i = row; i > 0; i--) {
                    cells[i] = Arrays.copyOf(cells[i - 1], cols);
                }
                cells[0] = new boolean[cols];
                r++;
            }
        }
        return cleared;
    }


    public boolean[][] getCellsCopy() {
        boolean[][] copy = new boolean[rows][cols];
        for (int i = 0; i < rows; i++) copy[i] = Arrays.copyOf(cells[i], cols);
        return copy;
    }
}
