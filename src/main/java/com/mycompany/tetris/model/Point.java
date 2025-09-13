package com.mycompany.tetris.model;

public final class Point {
    private final int x;
    private final int y;
    public Point(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public int getY() { return y; }
    public Point translate(int dx, int dy) { return new Point(x + dx, y + dy); }
}