package be.kdg.View.StarterScreen;

import be.kdg.Model.Dice;
import be.kdg.Model.GameSession;
import be.kdg.Model.Participant;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.InstructionsScreen.InstructionsPresenter;
import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.LoginScreen.LoginScreenPresenter;
import be.kdg.View.LoginScreen.LoginScreenView;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.WindowEvent;

import java.util.ArrayList;

public class StartScreenPresenter {
    private StartScreenView startScreenView;
    private Alert alert;
    public StartScreenPresenter(StartScreenView view) {
        this.startScreenView = view;
        addEventHandlers();
    }
    private void addEventHandlers() {
        startScreenView.getloginbutton().setOnAction(e -> {
            LoginScreenView loginScreenView= new LoginScreenView();
            startScreenView.getScene().setRoot(loginScreenView);
            LoginScreenPresenter loginScreenPresenter= new LoginScreenPresenter(loginScreenView);
            loginScreenView.getScene().getWindow();
        });

        startScreenView.getInstructionButton().setOnAction(e -> {
            InstructionsView instructionsView= new InstructionsView();
            startScreenView.getScene().setRoot(instructionsView);
            InstructionsPresenter instructionsPresenter = new InstructionsPresenter(instructionsView);
            instructionsPresenter.setPreviousScreen("StarterScreen");
            instructionsView.getScene().getWindow();

        });
        startScreenView.getGameButton().setOnAction(e -> {
            BoardView boardView = new BoardView();
            startScreenView.getScene().setRoot(boardView);
            Dice dice = new Dice();
            GamePresenter gamePresenter = new GamePresenter(boardView, dice);
            boardView.getScene().getWindow();
        });
        startScreenView.getLeaderboardButton().setOnAction(e -> {
            //create view and presenter
        });
        ////////////////////**********CLOSE THE WINDOW**********/////////////////////////
        if (startScreenView.getScene() != null && startScreenView.getScene().getWindow() != null) {
            startScreenView.getScene().getWindow().setOnCloseRequest(wEvent -> closeApplication(wEvent));
        }

    }

    private void closeApplication(WindowEvent event ) {
            alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Opps! ");
            alert.setContentText("DO YOU REALLY WANT TO LEAVE ME?");
            alert.getButtonTypes().clear();
            ButtonType no = new ButtonType("NOOOO!!!");
            ButtonType yes = new ButtonType("YESSSSSS!!!!");
            alert.getButtonTypes().addAll(no, yes);
            alert.showAndWait();
            if (alert.getResult() == null || alert.getResult().equals(no)) {
                event.consume();
    }
}}