package com.mycompany.tetris;

import com.mycompany.tetris.model.*;
import com.mycompany.tetris.service.*;
import com.mycompany.tetris.util.RotationStateConverter;
import com.mycompany.tetris.confing.*;

import com.mycompany.tetris.model.Point;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

class BoardTest {
    private Board board;
    private Tetromino iPiece;

    @BeforeEach
    void setup() {
        board = new Board(4, 4);
        Map<String, List<List<Integer>>> raw = TetrominoConfigLoader.loadDefaultRotationMap();
        Map<String, List<Point[]>> states = RotationStateConverter.convert(raw);
        iPiece = new Tetromino("I", states.get("I"));
    }

    @Test
    void canPlace_emptyBoard_returnsTrue() {
        iPiece.setPosition(new Point(0, 0));
        assertTrue(board.canPlace(iPiece));
    }

    @Test
    void canPlace_outOfBounds_returnsFalse() {
        iPiece.setPosition(new Point(-1, 0));
        assertFalse(board.canPlace(iPiece));
    }

    @Test
    void placeAndClearFullLine() {
        for (int x = 0; x < 4; x++) {
            Point[] singleShape = new Point[] { new Point(0, 0) };
            List<Point[]> shape = Collections.singletonList(singleShape);
            Tetromino single = new Tetromino("single", shape);

            single.setPosition(new Point(x, 3));
            board.place(single);
        }

        int cleared = board.clearFullLines();
        assertEquals(1, cleared);
        assertFalse(board.getCellsCopy()[3][0]);
    }

}
