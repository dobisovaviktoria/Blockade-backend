package be.kdg.View.GameScreen;

import be.kdg.Model.Dice;
import be.kdg.Model.GameSession;
import be.kdg.View.InstructionsScreen.InstructionsPresenter;
import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class GamePresenter {
    private BoardView boardView;
    private Dice dice;


    public GamePresenter(BoardView view, Dice dice) {
        this.dice = dice;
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
            instructionsPresenter.setPreviousScreen("BoardView");
            instructionsView.getScene().getWindow();

        });
        boardView.getRollButton().setOnAction(e ->{
             Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.15), event -> {
                dice.rollDice();
                int value = dice.getValue();
                boardView.getDie().setImage(new Image("/img/dice/die" + value + ".jpg"));
            }));
            timeline.setCycleCount(Animation.INDEFINITE);
            timeline.play();

            // Stop automatic image switching after 5 seconds
            Timeline stopTimeline = new Timeline(new KeyFrame(Duration.seconds(1), event -> {
                timeline.stop();
                 dice.rollDice();
                 int finalValue = dice.getValue();
                 boardView.getDie().setImage(new Image("/img/dice/die" + finalValue + ".jpg"));
            }));
            stopTimeline.play();
        });
    }

    BoardView getBoardView() {
        return boardView;
    }
}
