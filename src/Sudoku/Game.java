package Sudoku;

import javafx.scene.layout.*;
import java.util.*;
import javafx.geometry.*;
import javafx.scene.image.*;
import javafx.scene.control.*;
import javafx.event.*;
import javafx.application.Platform;

public class Game extends FlowPane{
    private static final int[] DIFFICULTY_MAP = {63, 50, 36, 18};

    private static final Image PENCIL = new Image("file:resources/pencil.jpg");
    private static final Rectangle2D PENCIL_OFF = new Rectangle2D(0, 0, 1100, 1100);
    private static final Rectangle2D PENCIL_ON = new Rectangle2D(1101, 0, 1100, 1100);
    public static final int SIZE = 3;
    private Board board;
    private Button backButton = new Button("Back");

    public Game(int difficulty){
        super(50, 50);
        board = new Board();

        ImageView view = new ImageView(PENCIL);
        view.setViewport(PENCIL_OFF);
        view.setFitWidth(50);
        view.setPreserveRatio(true);
        view.setOnMouseClicked((e) -> {
            Square.pencil = !Square.pencil;
            if (Square.pencil)
                view.setViewport(PENCIL_ON);
            else view.setViewport(PENCIL_OFF);
        });

        backButton.setCancelButton(true);
        backButton.addEventHandler(ActionEvent.ACTION, (e) -> {
            App.scene.setRoot(App.titlescreen);
        });

        getChildren().addAll(board, view, backButton);
        setAlignment(Pos.CENTER);

        Platform.runLater(() -> displayNums(difficulty));
    }

    public Board getBoard(){return board;}

    public void displayNums(int difficulty){
        Square[][] arr = board.getSquares();

        ArrayList<Square> squares = new ArrayList<>();

        for (int r = 0; r < arr.length; r++){
            squares.addAll(Arrays.asList(arr[r]));
        }

        for (int i = 0; i < DIFFICULTY_MAP[difficulty]; i++){
            int index = (int) (Math.random() * squares.size());
            Square sq = squares.remove(index);
            sq.lock();
            sq.removeNotes();

            sq.display(sq.val());
        }
    }
}
