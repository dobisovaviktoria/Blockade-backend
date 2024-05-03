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

    /**
     * Layouts the pawns on the board.
     *
     * This method adds the red, green, yellow, and blue pawns to the board, sets their column span,
     * margin, and style.
     */
    public void layoutPawns() {
        // Add red pawns
        add(redPawns, Colors.RED.getStartX() - 1, Colors.RED.getStartY());
        setColumnSpan(redPawns, (int) Constants.COLUMN_SPAN_PAWN);
        setMargin(redPawns, new Insets(Main.screenHeight * 0.005, 0, Main.screenWidth * 0.002, 0));
        redPawns.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");

        // Add green pawns
        add(greenPawn, Colors.GREEN.getStartX() - 1, Colors.GREEN.getStartY());
        setColumnSpan(greenPawn, (int) Constants.COLUMN_SPAN_PAWN);
        setMargin(greenPawn, new Insets(Main.screenHeight * 0.005, 0, Main.screenWidth * 0.002, 0));
        greenPawn.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");

        // Add yellow pawns
        add(yellowPawn, Colors.YELLOW.getStartX() - 1, Colors.YELLOW.getStartY());
        setColumnSpan(yellowPawn, (int) Constants.COLUMN_SPAN_PAWN);
        setMargin(yellowPawn, new Insets(Main.screenHeight * 0.005, 0, Main.screenWidth * 0.002, 0));
        yellowPawn.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");

        // Add blue pawns
        add(bluePawn, Colors.BLUE.getStartX() - 1, Colors.BLUE.getStartY());
        setColumnSpan(bluePawn, (int) Constants.COLUMN_SPAN_PAWN);
        setMargin(bluePawn, new Insets(Main.screenHeight * 0.005, 0, Main.screenWidth * 0.002, 0));
        bluePawn.setStyle("-fx-border-colors: #9C7336; -fx-border-width: 1px;");
    }

    /**
     * Initializes the button box by adding buttons and setting its position and dimensions.
     */
    public void intialiseButtonBox(){
        buttonBox = new VBox(5);

        buttonBox.getChildren().addAll(rollButton);
        buttonBox.getChildren().addAll(rules);
        buttonBox.getChildren().addAll(saveAndQuit);
        add(buttonBox, COLUMNS+5, ROWS/2-1);
        // setMargin(buttonBox, new Insets(0, Main.screenWidth*0.05,0, Main.screenWidth*0.05));
        setRowSpan(buttonBox, 5);
    }

    /**
     * Initializes the nodes for the game screen.
     */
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

    /**
     * This method initializes the game board by creating and styling the cells.
     * The cells are added to the grid and their fill color is determined based on the state of the cell.
     */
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

    /**
     * This method sets the drop shadow effect on the available pawns of the current player.
     * The drop shadow effect is applied based on the color of the player's pawns.
     *
     * @param currentPlayer The current player whose pawns need to have the drop shadow effect.
     */
    public void availablePawns(Player currentPlayer){
        // Apply drop shadow effect based on player's color
        if (currentPlayer.getColor().toString().equalsIgnoreCase("red")){
            // Apply drop shadow effect to red pawns
            redPawns.setEffect(new DropShadow());
        } else if (currentPlayer.getColor().toString().equalsIgnoreCase("yellow")) {
            // Apply drop shadow effect to yellow pawns
            yellowPawn.setEffect(new DropShadow());
        } else if (currentPlayer.getColor().toString().equalsIgnoreCase("green")) {
            // Apply drop shadow effect to green pawns
            greenPawn.setEffect(new DropShadow());
        } else {
            // Apply drop shadow effect to blue pawns
            bluePawn.setEffect(new DropShadow());
        }

        // For each pawn of the current player
        for (int i = 0; i < currentPlayer.getPawns().size(); i++) {
            // If the pawn is not at its starting position
            if (currentPlayer.getPawns().get(i).getY() != currentPlayer.getPawns().get(i).getStartY()){
                // Create a new circle with the size of a cell
                Circle cell = new Circle(CELL_SIZE);
                // Set the fill color of the circle to the pawn's color
                cell.setFill(currentPlayer.getPawns().get(i).getColor().getPaint());
                // Apply drop shadow effect to the circle
                cell.setEffect(new DropShadow());
                // Add the circle to the board at the pawn's current position
                add(cell, currentPlayer.getPawns().get(i).getX(), currentPlayer.getPawns().get(i).getY());
            }
        }
    }

    /**
     * Initializes the pawns on the board based on the number of pawns of each color provided in the pawnsArray.
     * Each color has a specific image representation for its pawns.
     * The pawns are distributed in rows and columns based on the number of pawns of each color.
     * The layout of the pawns on the board is then updated.
     * @param pawnsArray an array containing the number of pawns for each color
     */
    public void initialisePawns(int[] pawnsArray) {
        // Initialize the list of pawn colors
        pawnColours = new ArrayList<>();
        for (int colour = 0; colour < Colors.values().length - 1; colour++) {
            pawnColours.add(Colors.values()[colour].toString().toLowerCase());
        }

        // Create separate VBox containers for each color of pawns
        redPawns = new VBox(1);
        greenPawn = new VBox(1);
        yellowPawn = new VBox(1);
        bluePawn = new VBox(1);
        pawns = new ArrayList<>(List.of(redPawns, greenPawn, yellowPawn, bluePawn));

        // Iterate over each color of pawns and distribute them on the board
        for (int i = 0; i < pawnColours.size(); i++) {
            String whichColour = pawnColours.get(i);

            int rowCount = 2; // Number of rows to distribute pawns
            int pawnsPerRow = 3; // Number of pawns per row
            int totalPawns = pawnsArray[i]; // Total pawns for the current color

            // Distribute pawns in rows and columns
            for (int k = 0; k < rowCount; k++) {
                HBox rowNumber = new HBox(1);

                for (int j = 0; j < pawnsPerRow; j++) {
                    if (totalPawns > 0) {
                        // Create an ImageView for each pawn with the corresponding color image
                        ImageView pawn = new ImageView(new Image("/img/" + whichColour + "-pawn.png"));
                        pawn.setFitHeight(Main.screenHeight * 0.055);
                        pawn.setFitWidth(Main.screenWidth * 0.035);
                        rowNumber.getChildren().add(pawn);
                        totalPawns--;
                    }
                }

                // Add the row of pawns to the corresponding color's VBox container
                pawns.get(i).getChildren().add(rowNumber);
            }
        }
        // Update the layout of the pawns on the board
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