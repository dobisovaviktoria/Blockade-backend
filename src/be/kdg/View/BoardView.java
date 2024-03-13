package be.kdg.View;

import be.kdg.Model.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;


public class BoardView extends GridPane {
    private Button rollButton;
    private Button rules;
    private Button saveAndQuit;
    VBox buttonBox;
    HBox rowBox;
    VBox board;

    private static final String buttonStyle = """
                -fx-background-color: #9CC993;
                -fx-text-fill: black;
                -fx-font-size: 14px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;

    private static final int ROWS = 14;
    private static final int COLUMNS = 17;
    private static final int CELL_SIZE = 20;// Adjust cell size as needed

    public BoardView() {
        initialiseNodes();
        initialiseBoard();
        layoutNodes();
    }

    private void layoutNodes() {
        buttonBox.getChildren().addAll(rollButton);
        buttonBox.getChildren().addAll(rules);
        buttonBox.getChildren().addAll(saveAndQuit);

        buttonBox.setAlignment(Pos.CENTER);
        add(buttonBox, 2, 1);
        setMargin(buttonBox, new Insets(10));

        add(board, 1, 1);
        setMargin(board, new Insets(20));

        setBackground(new Background(new BackgroundImage(
                new Image("/img/background.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Constants.WIDTH, Constants.HEIGHT, false, false,
                false, false))));
    }

    public void initialiseNodes() {
        rollButton = new Button("Roll");
        rollButton.setStyle(buttonStyle);

        rules = new Button("Rules");
        rules.setStyle(buttonStyle);

        saveAndQuit = new Button("Save and Quit");
        saveAndQuit.setStyle(buttonStyle);

        buttonBox = new VBox(10);
        board = new VBox(1);

    }

    public void initialiseBoard() {
        Color color = Color.rgb(136, 181, 127);

        // Create cells and add them to the grid
        for (int row = 0; row < ROWS; row++) {
            rowBox = new HBox(1);
            for (int col = 0; col < COLUMNS; col++) {
                Circle cell = new Circle(CELL_SIZE);

                if (row == 0 && col == 8) {
                    cell.setFill(color);
                } else if (row == 1 || row == 3 || row == 11 || row == 13) {
                    cell.setFill(color);
                } else if ((row == 2 && (col == 0 || col == 16)) || (row == 4 && col == 8)) {
                    cell.setFill(color);
                } else if ((row == 5 && col >= 6 && col <= 10) || (row == 7 && col >= 4 && col <= 12)) {
                    cell.setFill(color);
                } else if ((row == 6 && col == 6) || (row == 6 && col == 10)) {
                    cell.setFill(color);
                } else if ((row == 8 && (col == 4 || col == 12)) || (row == 9 && col >= 2 && col <= 14)) {
                    cell.setFill(color);
                } else if ((row == 10 && (col == 2 || col == 6 || col == 10 || col == 14))
                        || (row == 12 && (col == 0 || col == 4 || col == 8 || col == 12 || col == 16))
                        || (row == 14 && (col == 2 || col == 6 || col == 10 || col == 14))) {
                    cell.setFill(color);
                }
                else {
                    cell.setFill(Color.TRANSPARENT);
                }
                rowBox.getChildren().add(cell);
            }
            board.getChildren().add(rowBox);
        }
    }
}