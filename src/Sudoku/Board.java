package Sudoku;

import java.util.*;

import javafx.geometry.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.application.Platform;

public class Board extends GridPane{
    public static final int BOARD_SIZE = 9;
    private final int[][] intVals = new int[BOARD_SIZE][BOARD_SIZE];
    private final Square[][] vals = new Square[BOARD_SIZE][BOARD_SIZE];
    private final Sector[][] sectors = new Sector[Game.SIZE][Game.SIZE];

    private ArrayDeque<BoardState> boardDeque = new ArrayDeque<>();

    public Board(){
        setBackground(Background.fill(Color.BLACK));
        setAlignment(Pos.CENTER);
        setPadding(new Insets(3));

        setMinSize(474, 474);
        setPrefSize(474, 474);
        setMaxSize(474, 474);

        Platform.runLater(() -> {
            fillBoard();

            for (int r = 0; r < Game.SIZE; r++){
                for (int c = 0; c < Game.SIZE; c++){
                    sectors[r][c] = new Sector(r, c);

                    getChildren().add(sectors[r][c]);
                }
            }
        });
    }

    public Square get(int r, int c){return vals[r][c];}

    // Starts the method call to fill the board
    public void fillBoard(){
        boardDeque.push(new BoardState());

        fill(0, 0);

        for (int r = 0; r < BOARD_SIZE; r++){
            for (int c = 0; c < BOARD_SIZE; c++){
                vals[r][c] = new Square(r, c, intVals[r][c]);
            }
        }
    }

    /* Recursive method that uses an ArrayDeque to store each state of the board
     * as it goes down the chain of possibilities, popping the previous state if
     * no valid solution occurs at the next step.
     */
    private void fill(int r, int c){
        if (intVals[BOARD_SIZE - 1][BOARD_SIZE - 1] != 0) return; // Exit case 1: The board is full

        /* Wrap around to the next row once this one is finished
         * Or wrap around backwards when recursing to an earlier state
         */
        if (c == BOARD_SIZE) {
            c = 0;
            r++;
        } else if (c == -1){
            c = BOARD_SIZE - 1;
            r--;
        }

        ArrayList<Integer> valids = new ArrayList<>(); // Arraylist to store all valid options for the cell

        // Populate valids
        for (int i = 1; i <= BOARD_SIZE; i++){
            intVals[r][c] = i;
            if (isValid(intVals, r, c) && !boardDeque.peek().blockList().contains(i)) valids.add(i);
        }

        if (valids.size() == 0){
            BoardState lastState = boardDeque.pop();

            boardDeque.peek().block(lastState.getLast());
            intVals[r][c] = 0;

            fill(r, c - 1);
            return; // Exit Case 2: No valid options this branch
        }

        intVals[r][c] = valids.get((int) (Math.random() * valids.size()));
        boardDeque.push(new BoardState(intVals, intVals[r][c]));

        fill(r, c + 1);
    }

    //Returns the row of values specified by r
    private static int[] getRow(int[][] board, int r) {return board[r];}
    
    //Returns the column of values specified by c
    private static int[] getColumn(int[][] board, int c) {
        int[] out = new int[BOARD_SIZE];

        for (int i = 0; i < BOARD_SIZE; i++) out[i] = board[i][c];

        return out;
    }

    //Returns the 3x3 square containing the cell at row r and column c
    private static int[] getSector(int[][] board, int r, int c) {
        int[] out = new int[9];

        for (int i = 0; i < BOARD_SIZE; i++) out[i] = board[(r / 3) * 3 + i / 3][(c / 3) * 3 + i % 3];

        return out;
    }

    public Square[] getRowSquares(int r){return vals[r];}
    public Square[] getColSquares(int c){
        Square[] out = new Square[BOARD_SIZE];

        for (int i = 0; i < BOARD_SIZE; i++) out[i] = vals[i][c];

        return out;
    }
    public Square[] getSectorSquares(int r, int c){
        Square[] out = new Square[9];

        for (int i = 0; i < BOARD_SIZE; i++) out[i] = vals[(r / 3) * 3 + i / 3][(c / 3) * 3 + i % 3];

        return out;
    }
    public Square[][] getSquares(){return vals;}
    public int[][] getUserVals(){
        int[][] out = new int[BOARD_SIZE][BOARD_SIZE];

        for (int r = 0; r < BOARD_SIZE; r++){
            for (int c = 0; c < BOARD_SIZE; c++){
                if (!vals[r][c].isLocked())
                    out[r][c] = vals[r][c].getUserVal();
                else out[r][c] = vals[r][c].val();
            }
        }

        return out;
    }
    public boolean userIsValid(){
        int[][] board = getUserVals();

        for (int r = 0; r < BOARD_SIZE; r++){
            for (int c = 0; c < BOARD_SIZE; c++){
                if (board[r][c] == 0 || !isValid(board, r, c)) return false;
            }
        }

        return true;
    }


    /* Returns true if there are no repeat values in the array,
     * false otherise
     */
    private static boolean partIsValid(int[] part) {
        String str = "";

        for (int i : part) {
            if (str.contains(i + "")) return false;

            if (i != 0) str += i;
        }

        return true;
    }

    /* Returns true if each part (row, column, square) containing
     * the cell at row r and column c is valid
     */
    public static boolean isValid(int[][] board, int r, int c) {
        return partIsValid(getRow(board, r))
            && partIsValid(getColumn(board, c))
            && partIsValid(getSector(board, r, c));
    }

    /* Returns a string representation of the board formatted
     * as a sudoku grid, with ASCII art of the lines
     */
    @Override
    public String toString(){
        String out = "";
        for (int r = 0; r < BOARD_SIZE; r++) {
            if (r != 0 && r % 3 == 0)
                out += "------+-------+------\n";
            
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (c != 0 && c % 3 == 0)
                    out += "| ";
                out += intVals[r][c] + " ";
            }

            if (r < 8) out += "\n";
        }
        return out;
    }
}
