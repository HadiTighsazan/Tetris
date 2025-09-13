package com.mycompany.tetris.model;

import java.util.List;

public class Tetromino {
    private final String id;
    private int rotationIndex;
    private Point position;
    private final List<Point[]> rotationStates;

    public Tetromino(String id, List<Point[]> rotationStates) {
        this.id = id;
        this.rotationStates = rotationStates;
        this.rotationIndex = 0;
        this.position = new Point(0, 0);
    }

    public String getId()          { return id; }
    public Point  getPosition()    { return position; }
    public void   setPosition(Point p) { this.position = p; }
    public Point[] getCurrentState()   { return rotationStates.get(rotationIndex); }

    public void rotateCW()  { rotationIndex = (rotationIndex + 1) % rotationStates.size(); }
    public void rotateCCW() { rotationIndex = (rotationIndex - 1 + rotationStates.size()) % rotationStates.size(); }
}