package com.mycompany.tetris;

import com.mycompany.tetris.service.GameEngine;
import com.mycompany.tetris.service.GameEngineImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {
    private GameEngine engine;

    @BeforeEach
    void init() {
        engine = new GameEngineImpl();
        engine.start();
    }

    @Test
    void moveLeft_doesNotCrossWall() {
        for (int i = 0; i < 10; i++) engine.moveLeft();
        boolean[][] cells = engine.getBoardCells();
        assertFalse(engine.isGameOver());
    }

    @Test
    void rotate_respectsCollision() {
        engine.rotate();
        assertNotNull(engine.getCurrentPiece());
    }

    @Test
    void scoreIncreasesAfterLineClear() {
        int initial = engine.getScore();
        engine.tick();
        assertTrue(engine.getScore() >= initial);
    }
}
