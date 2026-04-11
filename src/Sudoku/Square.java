package Sudoku;

import javafx.scene.shape.*;
import javafx.scene.paint.*;
import javafx.geometry.*;
import javafx.scene.layout.*;
import javafx.event.*;
import javafx.scene.input.*;
import javafx.scene.text.*;
import javafx.application.Platform;

public class Square extends Rectangle{
    static boolean pencil = false;
    private static final Font NORMAL_FONT = new Font(25);
    private static final Font PENCIL_FONT = new Font(10);

    private Sector parent;
    private final int val;
    private int userVal = 0;
    private Txt text;
    private boolean locked = false;
    private final int row, col;

    private Square[] r;
    private Square[] c;
    private Square[] s;

    Square(int row, int col, int val){
        setFill(Color.WHITE);
        setWidth(45);
        setHeight(45);
        setStrokeType(StrokeType.INSIDE);
        setFocusTraversable(true);

        GridPane.setValignment(this, VPos.CENTER);
        GridPane.setHalignment(this, HPos.CENTER);

        this.row = row;
        this.col = col;
        this.val = val;

        setHandler();
    }

    public void setParent(Sector parent){this.parent = parent;}
    public void setText(Txt text){this.text = text;}
    public void display(int num){text.setText(num + "");}
    
    /* Sets both the onMouseClickedProperty and
     * onKeyTypedProperty to handle user input
     */
    private void setHandler(){
        focusedProperty().addListener((obs, oldval, newval) -> {
            if (newval) handleFocusGain();
            else handleFocusLoss();
        });

        setOnMouseClicked(new EventHandler<MouseEvent>() {
            public void handle(MouseEvent m){
                requestFocus();
            }
        });

        setOnKeyTyped(new EventHandler<KeyEvent>() {
            public void handle(KeyEvent k){
                if (isFocused() && !locked){
                    switch (k.getCharacter()){
                        case "1", "2", "3", "4", "5", "6", "7", "8", "9" -> {
                            userVal = Integer.parseInt(k.getCharacter());
                            
                        }
                        case "\b" -> {userVal = -1;}
                        default -> {userVal = 0;}
                    }

                    text.setFill(Color.BLUE);

                    if (!pencil && userVal != 0){
                        text.setText("" + (userVal >= 1 ? userVal : ""));
                        if (userVal != -1){
                            if (App.game.getBoard().userIsValid()) Platform.runLater(() -> {endSequence();});
                            removeNotes();
                        }
                        else showNotes();
                    } else{
                        if (userVal > 0)
                            ((Txt) text.getNotePane().getChildren().get(userVal - 1)).toggleText();
                    }
                }
            }
        });
    }

    public void lock(){locked = true;}
    public boolean isLocked(){return locked;}

    public void removeNotes(){
        parent.getChildren().remove(text.getNotePane());
    }
    public void showNotes(){
        parent.getChildren().add(text.getNotePane());
    }

    public int getRow(){return row;}
    public int getCol(){return col;}

    public int val(){return val;}
    public void setUserVal(int val){userVal = val;}
    public int getUserVal(){return userVal;}

    private static void endSequence(){
        Square[][] board = App.game.getBoard().getSquares();
        for (int r = 0; r < Board.BOARD_SIZE; r++){
            for (int c = 0; c < Board.BOARD_SIZE; c++){
                board[r][c].setFill(Color.LIGHTGREEN);
            }
        }
    }

    // Highlights this square and the squares in its row, column, and sector
    public void handleFocusGain(){
        r = App.game.getBoard().getRowSquares(row);
        c = App.game.getBoard().getColSquares(col);
        s = App.game.getBoard().getSectorSquares(row, col);

        setFill(Color.LIGHTBLUE.brighter());
        
        for (int i = 0; i < Board.BOARD_SIZE; i++){
            if (!r[i].equals(this))
                r[i].setFill(Color.LIGHTGRAY);
            if (!c[i].equals(this))
                c[i].setFill(Color.LIGHTGRAY);
            if (!s[i].equals(this))
                s[i].setFill(Color.LIGHTGRAY);
        }
    }

    // Unhighlights previously clicked squares
    public void handleFocusLoss(){
        setFill(Color.WHITE);

        for (int i = 0; i < Board.BOARD_SIZE; i++){
                r[i].setFill(Color.WHITE);
                c[i].setFill(Color.WHITE);
                s[i].setFill(Color.WHITE);
        }
    }

    public static class Txt extends Text{
        private static ColumnConstraints cols = new ColumnConstraints(15);

        private Square parent;
        private GridPane notePane;
        private int row, col;
        private int pencilNum = 0;

        public Txt(int r, int c){
            notePane = new GridPane();

            setFont(NORMAL_FONT);
            this.row = r;
            this.col = c;

            notePane.getColumnConstraints().addAll(cols, cols, cols);

            notePane.setOnMouseClicked((m) -> {
                parent.requestFocus();
            });

            setOnMouseClicked((m) -> {
                parent.requestFocus();
            });
        }
        private Txt(Square parent){
            setFont(PENCIL_FONT);
            this.parent = parent;
            
            setFill(Color.BLUE);
        }

        public GridPane getNotePane(){return notePane;}

        public void setChildren(){
            notePane.setAlignment(Pos.CENTER);
            GridPane.setConstraints(notePane, col, row);

            for (int r = 0; r < Game.SIZE; r++){
                for (int c = 0; c < Game.SIZE; c++){
                    Txt t = new Txt(parent);
                    GridPane.setConstraints(t, c, r, 1, 1, HPos.CENTER, VPos.CENTER);
                    
                    t.setPencilNum(r * 3 + c % 3 + 1);

                    notePane.getChildren().add(t);
                }
            }
        }

        public void setParent(Square parent){
            this.parent = parent;

            setChildren();
        }
        public void setPencilNum(int num){
            pencilNum = num;
        }
        public void toggleText(){
            if (getText() == null || getText() == "")
                setText("" + pencilNum);
            else setText("");
        }
    }
}
