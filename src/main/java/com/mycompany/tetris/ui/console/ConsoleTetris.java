package com.mycompany.tetris.ui.console;

import com.mycompany.tetris.service.GameEngine;
import com.mycompany.tetris.service.GameEngineImpl;
import com.mycompany.tetris.model.Point;
import com.mycompany.tetris.model.Tetromino;

import java.util.Scanner;


public class ConsoleTetris {
    private final GameEngine engine = new GameEngineImpl();

    public void run() {
        engine.start();
        Scanner sc = new Scanner(System.in);
        while (!engine.isGameOver()) {
            render();
            System.out.print("Command [a← d→ w/r⟳ s↓ q quit]: ");
            String in = sc.nextLine().trim();
            if (in.isEmpty())
                in = "s";
            char c = Character.toLowerCase(in.charAt(0));
            switch (c) {
                case 'a' -> engine.moveLeft();
                case 'd' -> engine.moveRight();
                case 'w', 'r' -> engine.rotate();
                case 's' -> engine.tick();
                case 'q' -> {
                    System.out.println("Quit.");
                    return;
                }
                default  -> {}
            }
            engine.tick();
        }
        render();
        System.out.println("GAME OVER! Score: " + engine.getScore());
    }

    private void render() {
        boolean[][] board = engine.getBoardCells();
        Tetromino cur = engine.getCurrentPiece();
        boolean[][] temp = new boolean[board.length][board[0].length];
        for (int y = 0; y < board.length; y++)
            System.arraycopy(board[y], 0, temp[y], 0, board[0].length);
        if (cur != null) {
            for (Point p : cur.getCurrentState()) {
                int x = cur.getPosition().getX() + p.getX();
                int y = cur.getPosition().getY() + p.getY();
                if (y >= 0 && y < temp.length && x >= 0 && x < temp[0].length)
                    temp[y][x] = true;
            }
        }

        for (boolean[] row : temp) {
            StringBuilder sb = new StringBuilder();
            for (boolean cell : row) sb.append(cell ? "█" : "·");
            System.out.println(sb);
        }
        System.out.println("Score: " + engine.getScore());
    }

    public static void main(String[] args) {
        new ConsoleTetris().run();
    }
}
