package Sudoku;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.scene.control.*;
import javafx.geometry.*;
import javafx.event.*;

public class App extends Application {
    public static Game game;
    static GridPane titlescreen;
    static Scene scene;

    @Override public void start(Stage stage) {
        Text title = new Text("SUDOKU");
        title.setFont(new Font(100));
        GridPane.setConstraints(title, 0, 0, 4, 1);

        titlescreen = new GridPane();

        ToggleGroup selection = new ToggleGroup();
        RadioButton[] selector = {new RadioButton("Easy"), new RadioButton("Medium"), new RadioButton("Hard"), new RadioButton("Very Hard")};
        
        for (int i = 0; i < selector.length; i++){
            selector[i].setToggleGroup(selection);
            GridPane.setConstraints(selector[i], 1, i + 1);
        }

        selector[0].setSelected(true);

        Button start = new Button("Play!");
        start.addEventHandler(ActionEvent.ACTION, (e) -> {
            RadioButton difficulty = (RadioButton) selection.getSelectedToggle();
            game = new Game(selection.getToggles().indexOf(difficulty));
            scene.setRoot(game);
        });
        GridPane.setConstraints(start, 2, 3);

        titlescreen.getChildren().addAll(title, start);
        titlescreen.getChildren().addAll(selector);
        titlescreen.setAlignment(Pos.CENTER);

        scene = new Scene(titlescreen, 1440, 760);
        

        stage.getIcons().add(new Image("file:resources/icon.jpg"));
        stage.setTitle("Sudoku");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
