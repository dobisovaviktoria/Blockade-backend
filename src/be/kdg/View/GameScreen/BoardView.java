package be.kdg.View.GameScreen;

import be.kdg.Main;
import be.kdg.Model.Board;
import be.kdg.Model.Colors;
import be.kdg.Model.Player;
import be.kdg.View.Constants;
import javafx.geometry.Insets;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.StrokeType;

import java.util.ArrayList;
import java.util.List;


public class BoardView extends GridPane {
    private Button goBackButton;
    private Button rollButton;
    private Button rules;
    private Button saveAndQuit;
    private  VBox buttonBox;
    private ImageView die;
    private VBox redPawns;
    private VBox greenPawn;
    private VBox yellowPawn;
    private VBox bluePawn;
    private List<String> pawnColours;
    private List<VBox> pawns;
    private int[] totalPawnsArray = {5, 5, 5, 5};

    private Board board;
    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;

    private static final int ROWS = 14;
    private static final int COLUMNS = 17;
    private static final double CELL_SIZE = Constants.CELL_SIZE;// Adjust cell size as needed

    public BoardView(Board board){
        this.board = board;
        initialiseNodes();
        initialiseBoard();
        initialisePawns(totalPawnsArray);
        intialiseButtonBox();
        layoutNodes();
    }


    public void layoutNodes() {
        setPadding(new Insets(Main.screenHeight*0.03,  Main.screenWidth*0.02,Main.screenHeight*0.03, Main.screenWidth*0.04));

        add(goBackButton, 0, 0);
        setMargin(goBackButton, new Insets(Main.screenHeight*0,   Main.screenWidth*0,Main.screenHeight*0.03, Main.screenWidth*0.04));
        setColumnSpan(goBackButton, 5);


        add(die, 0, ROWS/2);
        die.setFitWidth(40);
        die.setFitHeight(40);

        setBackground(new Background(new BackgroundImage(
                new Image("/img/background.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth, Main.screenHeight,
                false, false, false, false))));
    }

    public void layoutPawns(){
        add(redPawns, Colors.RED.getStartX()-1, Colors.RED.getStartY());
        setColumnSpan(redPawns,(int)Constants.COLUMN_SPAN_PAWN);
        setMargin(redPawns, new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        redPawns.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");

        add(greenPawn, Colors.GREEN.getStartX()-1, Colors.GREEN.getStartY());
        setColumnSpan(greenPawn, (int)Constants.COLUMN_SPAN_PAWN);
        setMargin(greenPawn, new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        greenPawn.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");


        add(yellowPawn, Colors.YELLOW.getStartX()-1, Colors.YELLOW.getStartY());
        setColumnSpan(yellowPawn,(int) Constants.COLUMN_SPAN_PAWN);
        setMargin(yellowPawn, new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        yellowPawn.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");

        add(bluePawn, Colors.BLUE.getStartX()-1, Colors.BLUE.getStartY());
        setColumnSpan(bluePawn, (int)Constants.COLUMN_SPAN_PAWN);
        setMargin(bluePawn, new Insets(Main.screenHeight*0.005,0,Main.screenWidth*0.002,0));
        bluePawn.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");
    }

    public void intialiseButtonBox(){
        buttonBox = new VBox(5);

        buttonBox.getChildren().addAll(rollButton);
        buttonBox.getChildren().addAll(rules);
        buttonBox.getChildren().addAll(saveAndQuit);
        add(buttonBox, COLUMNS+5, ROWS/2-1);
        // setMargin(buttonBox, new Insets(0, Main.screenWidth*0.05,0, Main.screenWidth*0.05));
        setRowSpan(buttonBox, 5);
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
    }

    public void initialiseBoard() {
        Color colors = Constants.CELL_COLOUR;
        // Create cells and add them to the grid
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                Circle cell = new Circle(CELL_SIZE);
                if (board.getCells()[row][col].getIsOccupiedBy() != null){
                    if (board.getCells()[row][col].isPossiblePosition()){
                        cell.setFill(board.getCells()[row][col].getIsOccupiedBy().getColor().getPaint());
                        cell.setStroke(Color.BLACK); // Set the border color
                        cell.setStrokeWidth(2); // Set the border width
                        cell.setStrokeType(StrokeType.INSIDE); // Set the stroke type to INSIDE;
                    } else {
                        cell.setFill(board.getCells()[row][col].getIsOccupiedBy().getColor().getPaint());
                    }
                } else if (board.getCells()[row][col].isCell()) {
                    if (board.getCells()[row][col].isPossiblePosition()){
                        cell.setFill(Constants.POSSIBLE_POSITION_CELL_COLOUR);

                    } else {
                        cell.setFill(colors);
                    }
                } else{
                    cell.setFill(Color.TRANSPARENT);
                }
                add(cell, col, row);
            }
        }
    }

    public void availablePawns(Player currentPlayer){
        if (currentPlayer.getColor().toString().equalsIgnoreCase("red")){
            redPawns.setEffect(new DropShadow());
        } else if (currentPlayer.getColor().toString().equalsIgnoreCase("yellow")) {
            yellowPawn.setEffect(new DropShadow());
        } else if (currentPlayer.getColor().toString().equalsIgnoreCase("green")) {
            greenPawn.setEffect(new DropShadow());
        } else {
            bluePawn.setEffect(new DropShadow());
        }

        for (int i = 0; i < currentPlayer.getPawns().size(); i++) {
            if (currentPlayer.getPawns().get(i).getY() != currentPlayer.getPawns().get(i).getStartY()){
                Circle cell = new Circle(CELL_SIZE);
                cell.setFill(currentPlayer.getPawns().get(i).getColor().getPaint());
                cell.setEffect(new DropShadow());
                add(cell, currentPlayer.getPawns().get(i).getX(), currentPlayer.getPawns().get(i).getY());
            }
        }
    }

    public void initialisePawns(int[] pawnsArray) {
        pawnColours = new ArrayList<>();
        for (int colour = 0; colour < Colors.values().length-1; colour++) {
            pawnColours.add(Colors.values()[colour].toString().toLowerCase());
        }

        redPawns = new VBox(1);
        greenPawn = new VBox(1);
        yellowPawn = new VBox(1);
        bluePawn = new VBox(1);
        pawns = new ArrayList<>(List.of(redPawns, greenPawn, yellowPawn, bluePawn));

        for (int i = 0; i < pawnColours.size(); i++) {
            String whichColour = pawnColours.get(i);

            int rowCount = 2;
            int pawnsPerRow = 3;
            int totalPawns = pawnsArray[i];

            for (int k = 0; k < rowCount; k++) {
                HBox rowNumber = new HBox(1);

                for (int j = 0; j < pawnsPerRow; j++) {
                    if (totalPawns>0){
                        ImageView pawn = new ImageView(new Image("/img/"+ whichColour +"-pawn.png"));
                        pawn.setFitHeight(Main.screenHeight*0.055);
                        pawn.setFitWidth(Main.screenWidth*0.035);
                        rowNumber.getChildren().add(pawn);
                        totalPawns--;
                    }
                }

                pawns.get(i).getChildren().add(rowNumber);
            }
        }
        layoutPawns();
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

    ImageView getDie() {
        return die;
    }

    public double getCellSize(){
        return CELL_SIZE;
    }

    public void setTotalPawnsArray(int where, int what) {
        this.totalPawnsArray[where] = what;
    }

    public int[] getTotalPawnsArray() {
        return totalPawnsArray;
    }

    public VBox getRedPawns() {
        return redPawns;
    }

    public void setRedPawns(VBox redPawns) {
        this.redPawns = redPawns;
    }

    public VBox getGreenPawn() {
        return greenPawn;
    }

    public void setGreenPawn(VBox greenPawn) {
        this.greenPawn = greenPawn;
    }

    public VBox getYellowPawn() {
        return yellowPawn;
    }

    public void setYellowPawn(VBox yellowPawn) {
        this.yellowPawn = yellowPawn;
    }

    public VBox getBluePawn() {
        return bluePawn;
    }

    public void setBluePawn(VBox bluePawn) {
        this.bluePawn = bluePawn;
    }
}