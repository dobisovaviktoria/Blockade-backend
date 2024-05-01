package be.kdg.View.GameScreen;

import be.kdg.Main;
import be.kdg.Model.*;
import be.kdg.View.Constants;
import be.kdg.View.InstructionsScreen.InstructionsPresenter;
import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.View.WinnerScreen.WinnerScreenPresenter;
import be.kdg.View.WinnerScreen.WinnerScreenView;
import be.kdg.database.DBOperations;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.StrokeType;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.util.Random;

import static be.kdg.Model.Board.cells;

public class GamePresenter {
    private BoardView boardView;
    private Dice dice;
    private Board board;
    private GameSession gameSession;
    private boolean clickedTwice = false;

    public GamePresenter(BoardView view, GameSession gameSession, Dice dice, Board board) {
        this.gameSession = gameSession;
        this.dice = dice;
        this.board = board;
        this.boardView = view;
        addEventHandlers();
    }
    public void addEventHandlers(){
        boardView.getGoBackButton().setOnAction(e -> {
            StartScreenView startScreenView = new StartScreenView();
            boardView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });
        boardView.getRules().setOnAction(e -> {
            InstructionsView instructionsView= new InstructionsView();
            boardView.getScene().setRoot(instructionsView);
            InstructionsPresenter instructionsPresenter = new InstructionsPresenter(instructionsView,gameSession, boardView);
            instructionsView.getScene().getWindow();

        });
        boardView.getRollButton().setOnAction(e ->{
            gameSession.startGameLoop();
            getTimeline();

            gameSession.clearValidCells();
            refreshBoard();

            getPawnsOutOFHouse();
            movePieceOnBoard();
        });
    }

    private void getPawnsOutOFHouse(){

        VBox pawnHouse;
        if (gameSession.getCurrentPlayer().getColor().toString().equalsIgnoreCase("red")){
            pawnHouse = boardView.getRedPawns();
        } else if (gameSession.getCurrentPlayer().getColor().toString().equalsIgnoreCase("yellow")) {
            pawnHouse = boardView.getYellowPawn();
        } else if (gameSession.getCurrentPlayer().getColor().toString().equalsIgnoreCase("green")) {
            pawnHouse = boardView.getGreenPawn();
        } else {
            pawnHouse = boardView.getBluePawn();
        }

        pawnHouse.setOnMouseClicked(event -> {
            refreshBoard();
            int whichPawn = -1;
            for (int i = 0; i < gameSession.getCurrentPlayer().getPawns().size(); i++) {
                if (gameSession.getCurrentPlayer().getPawns().get(i).getY() == gameSession.getCurrentPlayer().getColor().getStartY()){
                    gameSession.setCurrentPiece(gameSession.getCurrentPlayer().getPawns().get(i));
                    whichPawn = i;
                    break;
                }
            }
            if (gameSession.getCurrentPiece() != null){
                // we keep track of last pawn clicked
                gameSession.getCurrentPlayer().movePawn((Pawn) gameSession.getCurrentPiece(), board, dice);
                System.out.println(board);
                refreshBoard();
            }
        });
    }
    private void movePieceOnBoard() {
        boardView.setOnMouseClicked(event -> {
            Circle circle = (Circle) event.getTarget();
            int y = GridPane.getRowIndex(circle);
            int x = GridPane.getColumnIndex(circle);

            Cell clickedCell = board.getCells()[y][x];
            Piece currentPiece = gameSession.getCurrentPiece();

            if (clickedCell.getIsOccupiedBy() == null && clickedCell.isPossiblePosition()) {
                movePieceToEmptyCell(currentPiece, x, y);
            } else if (clickedCell.getIsOccupiedBy() instanceof Block && clickedCell.isPossiblePosition()) {
                movePawnAndHandleBlock(currentPiece, x, y);
            } else if (clickedCell.getIsOccupiedBy() instanceof Pawn && clickedCell.isPossiblePosition()) {
                movePawnAndHandleOccupiedPawn(currentPiece, x, y);
            } else if (clickedCell.getIsOccupiedBy() instanceof Pawn) {
                setCurrentPawnAndRefreshBoard(clickedCell);
            }
        });
    }

    private void movePieceToEmptyCell(Piece currentPiece, int x, int y) {
        int oldY = currentPiece.getY();
        int oldX = currentPiece.getX();
        cells[oldY][oldX].setIsOccupiedBy(null);
        cells[y][x].setIsOccupiedBy(currentPiece);
        currentPiece.setPosition(x, y);
        gameSession.clearValidCells();
        refreshBoard();
    }
    private void movePawnAndHandleOccupiedPawn(Piece currentPiece, int x, int y){
        Pawn pawn = (Pawn) board.getCells()[y][x].getIsOccupiedBy();
        movePieceToEmptyCell(currentPiece, x, y);
        // send back the occupied pawn to it's starting position
        pawn.setX(pawn.getStartX());
        pawn.setY(pawn.getStartY());
        refreshBoard();
    }

    private void movePawnAndHandleBlock(Piece currentPiece, int x, int y) {
        Block block = (Block) board.getCells()[y][x].getIsOccupiedBy();
        movePieceToEmptyCell(currentPiece, x, y);
        gameSession.setCurrentPiece(block);
        for (int row = 0; row < 13; row++) {
            for (int col = 0; col< 17; col++) {
                Cell cell = board.getCells()[row][col];
                if (cell.getIsOccupiedBy() == null) {
                    cell.setPossiblePosition(true);
                }
            }
        }
        System.out.println(board);
        refreshBoard();
    }

    private void setCurrentPawnAndRefreshBoard(Cell clickedCell) {
        gameSession.setCurrentPiece(clickedCell.getIsOccupiedBy());
        gameSession.getCurrentPlayer().movePawn((Pawn) gameSession.getCurrentPiece(), board, dice);
        refreshBoard();
    }


    private void refreshBoard(){
        boardView.getChildren().removeIf(node -> node instanceof Circle);
        boardView.initialiseBoard();
        boardView.getChildren().removeIf(node -> node instanceof VBox);
        calculatingPawns();
        boardView.initialisePawns(boardView.getTotalPawnsArray());
        boardView.intialiseButtonBox();
    }

    private void calculatingPawns(){
        for (int i = 0; i < gameSession.getPlayers().size(); i++) {
            String colour = gameSession.getPlayers().get(i).getColor().toString();
            int totalPawn = 5;
            if (colour.equalsIgnoreCase("red")){
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.RED.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.RED.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(0,totalPawn);
            } else if (colour.equalsIgnoreCase("green")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.GREEN.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.GREEN.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(1,totalPawn);
            } else if (colour.equalsIgnoreCase("yellow")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.YELLOW.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.YELLOW.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(2,totalPawn);
            } else {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Colors.BLUE.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Colors.BLUE.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(3,totalPawn);
            }
        }


    }

    private Timeline getTimeline() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.15), event -> {
            Random random = new Random();
            int value = random.nextInt(6) + 1;
            boardView.getDie().setImage(new Image("/img/dice/die" + value + ".jpg"));
        }));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();

        // Stop automatic image switching after 5 seconds
        Timeline stopTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
            timeline.stop();
            int finalValue = gameSession.getDice().getValue();
            boardView.getDie().setImage(new Image("/img/dice/die" + finalValue + ".jpg"));
        }));
        stopTimeline.play(); // Play the stop timeline immediately

        return timeline; // Return the original timeline
    }

    public void updateView(){
        for (int i = 0; i < gameSession.getPlayers().size(); i++) {
            String colour = gameSession.getPlayers().get(i).getColor().toString();
            int totalPawn = 5;
            if (colour.equalsIgnoreCase("red")){
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != Colors.RED.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != Colors.RED.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(0,totalPawn);
            } else if (colour.equalsIgnoreCase("green")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != Colors.GREEN.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != Colors.GREEN.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(1,totalPawn);
            } else if (colour.equalsIgnoreCase("yellow")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != Colors.YELLOW.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != Colors.YELLOW.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(2,totalPawn);
            } else {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != Colors.BLUE.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != Colors.BLUE.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(3,totalPawn);
            }
        }
        boardView.getRedPawns().getChildren().clear();
        boardView.getYellowPawn().getChildren().clear();
        boardView.getGreenPawn().getChildren().clear();
        boardView.getBluePawn().getChildren().clear();
        boardView.initialisePawns(boardView.getTotalPawnsArray());

        boardView.add(boardView.getRedPawns(), Colors.RED.getStartX()-1, Colors.RED.getStartY());
        boardView.setColumnSpan(boardView.getRedPawns(),(int)Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getRedPawns(), new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        boardView.getRedPawns().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        boardView.add(boardView.getGreenPawn(), Colors.GREEN.getStartX()-1, Colors.GREEN.getStartY());
        boardView.setColumnSpan(boardView.getGreenPawn(), (int)Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getGreenPawn(), new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        boardView.getGreenPawn().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");


        boardView.add(boardView.getYellowPawn(), Colors.YELLOW.getStartX()-1, Colors.YELLOW.getStartY());
        boardView.setColumnSpan(boardView.getYellowPawn(),(int) Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getYellowPawn(), new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        boardView.getYellowPawn().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        boardView.add(boardView.getBluePawn(), Colors.BLUE.getStartX()-1, Colors.BLUE.getStartY());
        boardView.setColumnSpan(boardView.getBluePawn(), (int)Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getBluePawn(), new Insets(Main.screenHeight*0.005,0,Main.screenWidth*0.002,0));
        boardView.getBluePawn().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");
    }


    BoardView getBoardView() {
        return boardView;
    }

    public GameSession getGameSession() {
        return gameSession;
    }

}
