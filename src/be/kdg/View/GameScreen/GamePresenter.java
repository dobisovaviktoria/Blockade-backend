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
    private Timer gametimer;
    private boolean clickedTwice = false;

    public GamePresenter(BoardView view, GameSession gameSession, Dice dice, Board board) {
        this.gameSession = gameSession;
        this.dice = dice;
        this.board = board;
        this.boardView = view;
        this.gametimer = new Timer();
        gametimer.start();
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
            if (clickedTwice){
                for (int i = 0; i < gameSession.getValidCells().size(); i++) {
                    int x = gameSession.getValidCells().get(i).getX();
                    int y = gameSession.getValidCells().get(i).getY();
                    Circle circle = new Circle(boardView.getCellSize());
                    boardView.add(circle, x, y);
                    changeColours(Constants.CELL_COLOUR, x, y, circle);}
            }

            clickedTwice = true;

            gameSession.startGameLoop();
            System.out.println("Time elapsed : " +  gametimer.capture() + "S");
            Timeline stopTimeline = getTimeline();
            stopTimeline.play();

            //Different colour for all the cells that are possible positions
            for (int i = 0; i < gameSession.getValidCells().size(); i++) {
                int x = gameSession.getValidCells().get(i).getX();
                int y = gameSession.getValidCells().get(i).getY();
                Circle circle = new Circle(boardView.getCellSize());
                boardView.add(circle, x, y);
                changeColours(Constants.POSSIBLE_POSITION_CELL_COLOUR, x, y, circle);

                //Clicking the possible position cell
                circle.setOnMouseClicked(event ->{
                    clickedTwice = false;
                    if (!gameSession.isGameOver()) {
                        Circle pawn = new Circle(boardView.getCellSize());
                        boardView.add(pawn, x, y);
                        if (board.cells[y][x].getIsOccupiedBy() != null) {
                            gameSession.getCurrentPlayer().kickoutPlayer(board.cells[y][x].getIsOccupiedBy());
                        }
                        if (gameSession.getCurrentPlayer().getColor().toString().equalsIgnoreCase("red")) {
                            pawn.setFill(Color.RED);
                        } else if (gameSession.getCurrentPlayer().getColor().toString().equalsIgnoreCase("blue")) {
                            pawn.setFill(Color.BLUE);
                        } else if (gameSession.getCurrentPlayer().getColor().toString().equalsIgnoreCase("yellow")) {
                            pawn.setFill(Color.YELLOW);
                        } else {
                            pawn.setFill(Color.GREEN);
                        }

                        if (gameSession.getCurrentPlayer().getPawns().get(1).getY() != be.kdg.Model.Color.BLUE.getStartX()) {
                            Circle startingPosition = new Circle(boardView.getCellSize());
                            boardView.add(startingPosition, gameSession.getCurrentPlayer().getPawns().get(1).getX(), gameSession.getCurrentPlayer().getPawns().get(1).getY());
                            startingPosition.setFill(Constants.CELL_COLOUR);
                            board.cells[gameSession.getCurrentPlayer().getPawns().get(1).getY()][gameSession.getCurrentPlayer().getPawns().get(1).getX()].setOccupied(false);
                            board.cells[gameSession.getCurrentPlayer().getPawns().get(1).getY()][gameSession.getCurrentPlayer().getPawns().get(1).getX()].setIsOccupiedBy(null);
                        }

                        gameSession.getCurrentPlayer().getPawns().get(1).setPosition(x, y);
                        board.cells[y][x].setOccupied(true);
                        board.cells[y][x].setIsOccupiedBy(gameSession.getCurrentPlayer().getPawns().get(1));
                        board.cells[y][x].setBlocked(false);

                        //back to their original colour
                        changeColourBack(Constants.CELL_COLOUR, x, y);

                        updateView();

                        // handle gameOver
                        if (cells[0][8].getIsOccupiedBy() != null) {
                            gameSession.setDuration((int) gametimer.capture());
                            gameSession.setGameOver(true);
                            gameSession.setWinner(cells[0][8].getIsOccupiedBy().getColor().toString());
                            for (Participant participant: gameSession.getPlayers()) {
                                Player player = (Player) participant;
                                if (!player.getColor().toString().equalsIgnoreCase(gameSession.getWinner())){
                                    player.setLosses(player.getLosses()+1);
                                } else {
                                    player.setWins(player.getWins()+1);
                                }
                            }

                            for (be.kdg.Model.Color color: be.kdg.Model.Color.values()) {
                                if (color.toString().equalsIgnoreCase(gameSession.getWinner())){
                                    for (Participant participant:gameSession.getPlayers()) {
                                        if (participant.getColor().equals(color)){
                                            DBOperations.insertGame((Player) participant, gameSession);
                                        }
                                    }
                                }
                            }
                            for (Participant participant: gameSession.getPlayers()) {
                                DBOperations.insertPlayer((Player) participant);
                                DBOperations.insertStatistics((Player) participant, gameSession);
                            }


                            WinnerScreenView winnerScreenView = new WinnerScreenView();
                            boardView.getScene().setRoot(winnerScreenView);
                            WinnerScreenPresenter winnerScreenPresenter = new WinnerScreenPresenter(winnerScreenView,gameSession);
                            winnerScreenView.getScene().getWindow();
                        }
                    }
                });
            }
        });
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
        return stopTimeline;
    }

    public void updateView(){
        for (int i = 0; i < gameSession.getPlayers().size(); i++) {
            String colour = gameSession.getPlayers().get(i).getColor().toString();
            int totalPawn = 5;
            if (colour.equalsIgnoreCase("red")){
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Color.RED.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Color.RED.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(0,totalPawn);
            } else if (colour.equalsIgnoreCase("green")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Color.GREEN.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Color.GREEN.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(1,totalPawn);
            } else if (colour.equalsIgnoreCase("yellow")) {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Color.YELLOW.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Color.YELLOW.getStartY()){
                        totalPawn--;
                    }
                }
                boardView.setTotalPawnsArray(2,totalPawn);
            } else {
                for (int j = 0; j < gameSession.getPlayers().get(i).getPawns().size(); j++) {
                    if (gameSession.getPlayers().get(i).getPawns().get(j).getX() != be.kdg.Model.Color.BLUE.getStartX() || gameSession.getPlayers().get(i).getPawns().get(j).getY() != be.kdg.Model.Color.BLUE.getStartY()){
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
        boardView.initialisePawns();

        boardView.add(boardView.getRedPawns(), be.kdg.Model.Color.RED.getStartX()-1, be.kdg.Model.Color.RED.getStartY());
        boardView.setColumnSpan(boardView.getRedPawns(),(int)Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getRedPawns(), new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        boardView.getRedPawns().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        boardView.add(boardView.getGreenPawn(), be.kdg.Model.Color.GREEN.getStartX()-1, be.kdg.Model.Color.GREEN.getStartY());
        boardView.setColumnSpan(boardView.getGreenPawn(), (int)Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getGreenPawn(), new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        boardView.getGreenPawn().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");


        boardView.add(boardView.getYellowPawn(), be.kdg.Model.Color.YELLOW.getStartX()-1, be.kdg.Model.Color.YELLOW.getStartY());
        boardView.setColumnSpan(boardView.getYellowPawn(),(int) Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getYellowPawn(), new Insets(Main.screenHeight*0.005, 0, Main.screenWidth*0.002, 0));
        boardView.getYellowPawn().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");

        boardView.add(boardView.getBluePawn(), be.kdg.Model.Color.BLUE.getStartX()-1, be.kdg.Model.Color.BLUE.getStartY());
        boardView.setColumnSpan(boardView.getBluePawn(), (int)Constants.COLUMN_SPAN_PAWN);
        boardView.setMargin(boardView.getBluePawn(), new Insets(Main.screenHeight*0.005,0,Main.screenWidth*0.002,0));
        boardView.getBluePawn().setStyle("-fx-border-color: #9C7336; -fx-border-width: 1px;");
    }

    public void changeColours(Color color, int x, int y, Circle circle){
            if (!board.cells[y][x].isOccupied()){
                if (y != be.kdg.Model.Color.BLUE.getStartY()){
                    circle.setFill(color);
                }
                else {
                    circle.setFill(Color.TRANSPARENT);
                }
            }
            else {
                circle.setFill(Color.TRANSPARENT);
                circle.setStroke(Color.BLACK); // Set the border color
                circle.setStrokeWidth(2); // Set the border width
                circle.setStrokeType(StrokeType.INSIDE); // Set the stroke type to INSIDE;
            }
    }

    public void changeColourBack(Color color, int x, int y){
        for (int j = 0; j < gameSession.getValidCells().size(); j++) {
            int x1 = gameSession.getValidCells().get(j).getX();
            int y1 = gameSession.getValidCells().get(j).getY();
            if (x != x1 || y != y1) {
                Circle circle1 = new Circle(boardView.getCellSize());
                if (!board.cells[y1][x1].isOccupied()) {
                    boardView.add(circle1, x1, y1);
                    if (y1 != be.kdg.Model.Color.BLUE.getStartY()) {
                        circle1.setFill(color);
                    } else {
                        circle1.setFill(Color.TRANSPARENT);
                    }
                } else {
                    boardView.getChildren().removeIf(node -> boardView.getRowIndex(node) == y1 && boardView.getColumnIndex(node) == x1);
                    String colour = board.cells[y1][x1].getIsOccupiedBy().getColor().toString().toLowerCase();
                    Circle circle2 = new Circle(boardView.getCellSize());
                    boardView.add(circle2, x1, y1);
                    if (colour.equals("red")) {
                        circle2.setFill(Color.RED);
                    } else if (colour.equals("blue")) {
                        circle2.setFill(Color.BLUE);
                    } else if (colour.equals("yellow")) {
                        circle2.setFill(Color.YELLOW);
                    } else {
                        circle2.setFill(Color.GREEN);
                    }
                }
            }
        }
    }

    BoardView getBoardView() {
        return boardView;
    }

    public GameSession getGameSession() {
        return gameSession;
    }
}
