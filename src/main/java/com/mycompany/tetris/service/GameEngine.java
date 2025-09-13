package com.mycompany.tetris.service;

import com.mycompany.tetris.model.Tetromino;


public interface GameEngine {

    void start();


    void tick();


    void moveLeft();


    void moveRight();


    void rotate();


    boolean[][] getBoardCells();


    Tetromino getCurrentPiece();


    int getScore();


    boolean isGameOver();
}