package be.kdg.View.GameScreen;

import be.kdg.Model.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.ArrayList;
import java.util.List;


public class BoardView extends GridPane {
    private Button goBackButton;
    private Button rollButton;
    private Button rules;
    private Button saveAndQuit;
    VBox buttonBox;
    VBox redPawns;
    VBox greenPawn;
    VBox yellowPawn;
    VBox bluePawn;
    List<String> pawnColours;
    List<VBox> pawns;
    ImageView die;

    private static final String buttonStyle = """
                -fx-background-color: #9C7336;
                -fx-text-fill: white;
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
        initialisePawns();
        layoutNodes();
    }


    private void layoutNodes() {
        setPadding(new Insets(30, 50, 30, 50));

        add(goBackButton, 0, 0);
        setMargin(goBackButton, new Insets(10, 0, 20, 0));
        setColumnSpan(goBackButton, 2);

        buttonBox.getChildren().addAll(rollButton);
        buttonBox.getChildren().addAll(rules);
        buttonBox.getChildren().addAll(saveAndQuit);

        buttonBox.setAlignment(Pos.CENTER);
        add(buttonBox, COLUMNS+1, ROWS/2-1);
        setMargin(buttonBox, new Insets(10));
        setRowSpan(buttonBox, 4);

        add(die, 0, ROWS/2);
        die.setFitWidth(40);
        die.setFitHeight(40);
        add(redPawns, be.kdg.Model.Color.RED.getStartX()-1, be.kdg.Model.Color.RED.getStartY());
        setColumnSpan(redPawns, 4);
        setMargin(redPawns, new Insets(10, 0, 0, 0));
        redPawns.setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        add(greenPawn, be.kdg.Model.Color.GREEN.getStartX()-1, be.kdg.Model.Color.GREEN.getStartY());
        setColumnSpan(greenPawn, 4);
        setMargin(greenPawn, new Insets(10, 0, 0, 0));
        greenPawn.setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        add(yellowPawn, be.kdg.Model.Color.YELLOW.getStartX()-1, be.kdg.Model.Color.YELLOW.getStartY());
        setColumnSpan(yellowPawn, 4);
        setMargin(yellowPawn, new Insets(10, 0, 0, 0));
        yellowPawn.setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        add(bluePawn, be.kdg.Model.Color.BLUE.getStartX()-1, be.kdg.Model.Color.BLUE.getStartY());
        setColumnSpan(bluePawn, 4);
        setMargin(bluePawn, new Insets(10, 0, 0, 0));
        bluePawn.setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        setBackground(new Background(new BackgroundImage(
                new Image("/img/background.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Constants.WIDTH, Constants.HEIGHT, false, false,
                false, false))));
    }

    public void initialiseNodes() {
        goBackButton = new Button("Go Back");
        goBackButton.setStyle(buttonStyle);

        die = new ImageView("/img/dice/die1.jpg");

        rollButton = new Button("Roll");
        rollButton.setStyle(buttonStyle);

        rules = new Button("Rules");
        rules.setStyle(buttonStyle);

        saveAndQuit = new Button("Save and Quit");
        saveAndQuit.setStyle(buttonStyle);

        buttonBox = new VBox(10);

        pawnColours = new ArrayList<>();
        for (int colour = 0; colour < be.kdg.Model.Color.values().length-1; colour++) {
            pawnColours.add(be.kdg.Model.Color.values()[colour].toString().toLowerCase());
        }

        redPawns = new VBox(1);
        greenPawn = new VBox(1);
        yellowPawn = new VBox(1);
        bluePawn = new VBox(1);
        pawns = new ArrayList<>(List.of(redPawns, greenPawn, yellowPawn, bluePawn));
    }

    public void initialiseBoard() {
        //Color color = Color.rgb(136, 181, 127);
        Color color = Color.rgb(156, 115, 54);

        // Create cells and add them to the grid
        for (int row = 0; row < ROWS; row++) {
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
                add(cell, col, row);
            }
        }
    }

    public void initialisePawns() {
        for (int i = 0; i < pawnColours.size(); i++) {
            String whichColour = pawnColours.get(i);

            int rowCount = 2;
            int pawnsPerRow = 3;
            int totalPawns = 5;

            for (int k = 0; k < rowCount; k++) {
                HBox rowNumber = new HBox(1);

                for (int j = 0; j < pawnsPerRow; j++) {
                    if (totalPawns>0){
                        ImageView pawn = new ImageView(new Image("/img/"+ whichColour +"-pawn.png"));
                        pawn.setFitHeight(50);
                        pawn.setFitWidth(50);
                        rowNumber.getChildren().add(pawn);
                        totalPawns--;
                    }
                }

                pawns.get(i).getChildren().add(rowNumber);
            }
        }

    }

    Button getGoBackButton() {
        return goBackButton;
    }

    Button getRollButton() {
        return rollButton;
    }

    Button getRules() {
        return rules;
    }

    public ImageView getDie() {
        return die;
    }

    public VBox getRedPawns() {
        return redPawns;
    }

    public VBox getGreenPawn() {
        return greenPawn;
    }

    public VBox getYellowPawn() {
        return yellowPawn;
    }

    public VBox getBluePawn() {
        return bluePawn;
    }
}