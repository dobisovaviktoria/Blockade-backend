package be.kdg.View;

import be.kdg.Main;
import be.kdg.Model.Cell;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import static be.kdg.Model.Board.cells;

public class BoardView extends GridPane {
    private Button rollButton;
    private Button rules;
    private Button saveAndQuit;

    private static final int ROWS = 14;
    private static final int COLUMNS = 17;
    private static final int CELL_SIZE = 20;// Adjust cell size as needed

    public BoardView() {
        initialiseBoard();
        //initialiseNodes();
        //layoutNodes();
    }

    private void layoutNodes() {
        add(rollButton, 0, 0);
        add(rules, 0, 1);
        add(saveAndQuit, 0, 2);

        setAlignment(Pos.CENTER_RIGHT);
        setHgap(10);
        setVgap(10);
    }

    public void initialiseNodes() {
        rollButton = new Button("Roll");
        rules = new Button("Rules");
        saveAndQuit = new Button("Save and Quit");

    }

    //NOT WORKING YET!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
    public void initialiseBoard() {
        // Create cells and add them to the grid
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                Rectangle cell = new Rectangle(CELL_SIZE, CELL_SIZE);

                if (row == 0 && col == 8) {
                    cell.setFill(Color.LIGHTGRAY);
                } else if (row == 1 || row == 3 || row == 11 || row == 13) {
                    cell.setFill(Color.LIGHTGRAY);
                } else if ((row == 2 && (col == 0 || col == 16)) || (row == 4 && col == 8)) {
                    cell.setFill(Color.LIGHTGRAY);
                } else if ((row == 5 && col >= 6 && col <= 10) || (row == 7 && col >= 4 && col <= 12)) {
                    cell.setFill(Color.LIGHTGRAY);
                } else if ((row == 8 && (col == 4 || col == 12)) || (row == 9 && col >= 2 && col <= 14)) {
                    cell.setFill(Color.LIGHTGRAY);
                } else if ((row == 10 && (col == 2 || col == 6 || col == 10 || col == 14))
                        || (row == 12 && (col == 0 || col == 4 || col == 8 || col == 12 || col == 16))
                        || (row == 14 && (col == 2 || col == 6 || col == 10 || col == 14))) {
                    cell.setFill(Color.LIGHTGRAY);
                }
                //cell.setFill((row + col) % 2 == 0 ? Color.LIGHTGRAY : Color.DARKGRAY);
                add(cell, col, row);
            }
        }
    }
}