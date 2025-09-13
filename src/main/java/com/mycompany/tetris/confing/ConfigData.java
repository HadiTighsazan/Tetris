package com.mycompany.tetris.confing;

import java.util.List;
import java.util.Map;


public class ConfigData {

    private int rows;
    private int cols;
    private int speed;
    private boolean allowRotation;

    private Map<String, List<List<Integer>>> rotationMap;

    private Window window;
    private List<Resolution> presetResolutions;

    public int getRows()                  { return rows; }
    public void setRows(int rows)         { this.rows = rows; }

    public int getCols()                  { return cols; }
    public void setCols(int cols)         { this.cols = cols; }

    public int getSpeed()                 { return speed; }
    public void setSpeed(int speed)       { this.speed = speed; }

    public boolean isAllowRotation()      { return allowRotation; }
    public void setAllowRotation(boolean allowRotation) { this.allowRotation = allowRotation; }

    public Map<String, List<List<Integer>>> getRotationMap()      { return rotationMap; }
    public void setRotationMap(Map<String, List<List<Integer>>> map) { this.rotationMap = map; }

    public Window getWindow()             { return window; }
    public void setWindow(Window window)  { this.window = window; }

    public List<Resolution> getPresetResolutions()                   { return presetResolutions; }
    public void setPresetResolutions(List<Resolution> presetResolutions) { this.presetResolutions = presetResolutions; }

    public static ConfigData defaultConfig() {
        ConfigData c = new ConfigData();
        c.rows = 20;
        c.cols = 10;
        c.speed = 300;
        c.allowRotation = true;
        c.rotationMap = TetrominoConfigLoader.loadDefaultRotationMap();
        c.window = new Window(640, 480);
        c.presetResolutions = List.of(new Resolution(640,480), new Resolution(800,600));
        return c;
    }

    public static class Window {
        private int width, height;
        public Window() {}
        public Window(int w, int h) { this.width=w; this.height=h; }
        public int getWidth()  { return width; }  public void setWidth(int width)  { this.width = width; }
        public int getHeight() { return height; } public void setHeight(int height) { this.height = height; }
    }

    public static class Resolution {
        private int width, height;
        public Resolution() {}
        public Resolution(int w, int h) { this.width=w; this.height=h; }
        public int getWidth()  { return width; }  public void setWidth(int width)  { this.width = width; }
        public int getHeight() { return height; } public void setHeight(int height) { this.height = height; }
    }
}
