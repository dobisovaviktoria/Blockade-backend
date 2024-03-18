package be.kdg.View.GameScreen;

import be.kdg.Model.*;
import be.kdg.View.InstructionsScreen.InstructionsPresenter;
import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import javafx.scene.layout.GridPane;

import java.util.Random;

public class GamePresenter {
    private BoardView boardView;
    private Dice dice;
    private Board board;
    private GameSession gameSession;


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
            InstructionsPresenter instructionsPresenter = new InstructionsPresenter(instructionsView);
            instructionsView.getScene().getWindow();

        });
        boardView.getRollButton().setOnAction(e ->{
            gameSession.startGameLoop();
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
            stopTimeline.play();

            //Different colour for all the cells that are possible positions
            for (int i = 0; i < gameSession.getValidCells().size(); i++) {
                int x = gameSession.getValidCells().get(i).getX();
                int y = gameSession.getValidCells().get(i).getY();
                Circle circle = new Circle(20);
                boardView.add(circle, x, y);
                if (!board.cells[y][x].isOccupied()){
                    if (y != be.kdg.Model.Color.BLUE.getStartY()){
                        circle.setFill(Color.rgb(126, 85, 24));
                    }
                    else {
                        circle.setFill(Color.TRANSPARENT);
                    }
                }
                else {
                    circle.setFill(Color.TRANSPARENT);
                    circle.setStroke(Color.BLACK); // Set the border color
                    circle.setStrokeWidth(2); // Set the border width
                }



                //Clicking the possible position cell
                circle.setOnMouseClicked(event ->{
                    circle.setStrokeWidth(0);
                    Circle pawn = new Circle(20);
                    boardView.add(pawn, x, y);
                    if (gameSession.getCurrentPlayer().getColor().toString().toLowerCase().equals("red")){
                        pawn.setFill(Color.RED);
                    } else if (gameSession.getCurrentPlayer().getColor().toString().toLowerCase().equals("blue")) {
                        pawn.setFill(Color.BLUE);
                    }
                    else if (gameSession.getCurrentPlayer().getColor().toString().toLowerCase().equals("yellow")) {
                        pawn.setFill(Color.YELLOW);
                    }
                    else {
                        pawn.setFill(Color.GREEN);
                    }

                    if (gameSession.getCurrentPlayer().getPawns().get(1).getY() != be.kdg.Model.Color.BLUE.getStartX()){
                        Circle startingPosition = new Circle(20);
                        boardView.add(startingPosition, gameSession.getCurrentPlayer().getPawns().get(1).getX(), gameSession.getCurrentPlayer().getPawns().get(1).getY());
                        startingPosition.setFill(Color.rgb(156, 115, 54));
                        board.cells[gameSession.getCurrentPlayer().getPawns().get(1).getY()][gameSession.getCurrentPlayer().getPawns().get(1).getX()].setOccupied(false);
                    }

                    gameSession.getCurrentPlayer().getPawns().get(1).setPosition(x, y);
                    board.cells[y][x].setOccupied(true);

                    //back to their original colour
                    for (int j = 0; j < gameSession.getValidCells().size(); j++) {
                        int x1 = gameSession.getValidCells().get(j).getX();
                        int y1 = gameSession.getValidCells().get(j).getY();
                        if (x != x1 || y != y1){
                            Circle circle1 = new Circle(20);
                            if (!board.cells[y1][x1].isOccupied()) {
                                boardView.add(circle1, x1, y1);
                                if (y1 != be.kdg.Model.Color.BLUE.getStartY()) {
                                    circle1.setFill(Color.rgb(156, 115, 54));
                                } else {
                                    circle1.setFill(Color.TRANSPARENT);
                                }
                            }
                            else{
                                circle1.setFill(Color.TRANSPARENT);
                            }
                        }
                    }
                });
            }

        });
    }

    BoardView getBoardView() {
        return boardView;
    }
}
