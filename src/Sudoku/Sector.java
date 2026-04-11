package Sudoku;

import javafx.geometry.*;
import javafx.scene.layout.*;

public class Sector extends GridPane{
    private final Square[][] children = new Square[Game.SIZE][Game.SIZE];
    private final Square.Txt[][] nums = new Square.Txt[Game.SIZE][Game.SIZE];
    private final int row;
    private final int col;

    public Sector(int r, int c){
        super(3, 3);

        row = r;
        col = c;

        setPrefs(r, c);

        setSquares();
    }

    private void setPrefs(int r, int c){
        setAlignment(Pos.CENTER);

        setMinSize(156, 156);
        setPrefSize(156, 156);
        setMaxSize(156, 156);

        GridPane.setConstraints(this, c, r, 1, 1, HPos.CENTER, VPos.CENTER);
    }

    private void setSquares(){
        for (int r = 0; r < Game.SIZE; r++){
            for (int c = 0; c < Game.SIZE; c++){
                nums[r][c] = new Square.Txt(r, c);
                GridPane.setConstraints(nums[r][c], c, r, 1, 1, HPos.CENTER, VPos.CENTER);

                children[r][c] = App.game.getBoard().get(row * 3 + r, col * 3 + c);
                children[r][c].setText(nums[r][c]);
                children[r][c].setParent(this);
                nums[r][c].setParent(children[r][c]);
                GridPane.setConstraints(children[r][c], c, r, 1, 1, HPos.CENTER, VPos.CENTER);
                
                getChildren().addAll(children[r][c], nums[r][c], nums[r][c].getNotePane());
            }
        }
    }

    public Square[][] getSquares(){return children;}
}
