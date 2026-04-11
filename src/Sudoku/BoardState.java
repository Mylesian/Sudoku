package Sudoku;

import java.util.*;

public class BoardState {
    private int[][] state;
    private ArrayList<Integer> blockedints;
    private int lastPick;

    public BoardState(){
        state = new int[9][9];
        blockedints = new ArrayList<Integer>();
        lastPick = 0;
    }
    public BoardState(int[][] state, int lastPick){
        this.state = state;
        this.lastPick = lastPick;
        blockedints = new ArrayList<Integer>();
    }

    public void block(int n){
        blockedints.add(n);
    }

    public int[][] state(){
        return state;
    }
    public int getLast(){
        return lastPick;
    }
    public ArrayList<Integer> blockList(){
        return blockedints;
    }
}
