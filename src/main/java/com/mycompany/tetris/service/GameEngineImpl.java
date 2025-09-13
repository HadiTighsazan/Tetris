package com.mycompany.tetris.service;

import com.mycompany.tetris.confing.*;
import com.mycompany.tetris.model.*;
import com.mycompany.tetris.util.RotationStateConverter;

import java.util.Map;

public class GameEngineImpl implements GameEngine {
    private final Board board;
    private final PieceFactory factory;
    private Tetromino cur;
    private int score;
    private boolean over;

    public GameEngineImpl() {
        ConfigData cfg = ConfigurationManager.getInstance().getConfig();
        this.board = new Board(cfg.getRows(), cfg.getCols());
        Map<String, java.util.List<java.util.List<Integer>>> raw = cfg.getRotationMap();
        Map<String, java.util.List<Point[]>> states = RotationStateConverter.convert(raw);
        factory = new PieceFactory(states);
    }

    @Override public void start() {
        for (boolean[] row : board.getCellsCopy())
            java.util.Arrays.fill(row,false);
        score=0; over=false;
        spawn(); }
    private void spawn() {
        cur = factory.createRandom(new Point(board.getCols()/2-1,0));
        if (!board.canPlace(cur))
            over=true;
    }

    @Override public void tick() {
        if(over) return;
        moveDown(); }
    private void moveDown() {
        cur.setPosition(cur.getPosition().translate(0,1));
        if (!board.canPlace(cur)) {
            cur.setPosition(cur.getPosition().translate(0,-1));
            board.place(cur);
            score += switch(board.clearFullLines()){
                case 1->1;case 2->3;case 3->5;case 4->10;default->0;};
            spawn();
        }
    }
    @Override public void moveLeft(){
        moveHoriz(-1);}
    @Override public void moveRight(){ moveHoriz(1);}
    private void moveHoriz(int dx){ if(over)return;
        cur.setPosition(cur.getPosition().translate(dx,0));
        if(!board.canPlace(cur))
            cur.setPosition(cur.getPosition().translate(-dx,0));
    }
    @Override public void rotate(){
        if(over||!ConfigurationManager.getInstance().getConfig().isAllowRotation())
            return;
        cur.rotateCW();
        if(!board.canPlace(cur))
            cur.rotateCCW();
    }
    @Override public boolean[][] getBoardCells(){ return board.getCellsCopy(); }
    @Override public Tetromino getCurrentPiece(){ return cur; }
    @Override public int getScore(){ return score; }
    @Override public boolean isGameOver(){ return over; }
}
