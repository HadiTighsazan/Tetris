package com.mycompany.tetris.model;

import java.util.*;

public class PieceFactory {
    private final Map<String, List<Point[]>> stateMap;
    private final Random rnd = new Random();
    private final List<String> keys;

    public PieceFactory(Map<String, List<Point[]>> stateMap) {
        this.stateMap = stateMap;
        this.keys = new ArrayList<>(stateMap.keySet());
    }

    public Tetromino createRandom(Point start) {
        String id = keys.get(rnd.nextInt(keys.size()));
        Tetromino t = new Tetromino(id, stateMap.get(id));
        t.setPosition(start);
        return t;
    }
}