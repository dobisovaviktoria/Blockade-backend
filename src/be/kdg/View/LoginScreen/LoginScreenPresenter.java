package be.kdg.View.LoginScreen;


import be.kdg.Model.*;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

import java.util.ArrayList;

public class LoginScreenPresenter {
    LoginScreenView loginScreenView = new LoginScreenView();
    ArrayList<Participant> participants = new ArrayList<>();

    public LoginScreenPresenter( LoginScreenView loginScreenView) {
        loginScreenView.getGoBackButton().setOnAction(actionEvent -> {
            StartScreenView startScreenView= new StartScreenView();
            loginScreenView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter= new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
//            StartScreenView startScreenView= new StartScreenView();
//            // Create a new scene with mainScreenView
//            Scene scene = new Scene(startScreenView);
//            // Get the window (stage) from the scene
//            Stage stage = (Stage) loginScreenView.getScene().getWindow();
//            // Set the scene on the stage
//            stage.setScene(scene);
//            stage.setWidth(Constants.WIDTH);
//            stage.setHeight(Constants.HEIGHT);
//            stage.setResizable(false);
//            // Show the stage
//            stage.show();
//            StartScreenPresenter startScreenPresenter= new StartScreenPresenter(startScreenView);
        });
        //FILL OUT THE NAME 1 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName1().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player1Name = loginScreenView.getName1().getText();
                Player redParticipant = new Player(player1Name, Color.RED);
                participants.add(redParticipant);
                loginScreenView.getName1().clear();
            }
        });
        //FILL OUT THE NAME 2 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName2().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player2Name = loginScreenView.getName2().getText();
                Player greenParticipant = new Player(player2Name, Color.GREEN);
                participants.add(greenParticipant);
                loginScreenView.getName2().clear();
            }
        });
        //FILL OUT THE NAME 3 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName3().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player3Name = loginScreenView.getName3().getText();
                Player yellowParticipant = new Player(player3Name, Color.YELLOW);
                participants.add(yellowParticipant);
                loginScreenView.getName3().clear();
            }
        });
        //FILL OUT THE NAME 4  + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName4().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player4Name = loginScreenView.getName4().getText();
                Player blueParticipant = new Player(player4Name, Color.BLUE);
                participants.add(blueParticipant);
                loginScreenView.getName4().clear();
            }
        });
        loginScreenView.getToggleAI1().setOnAction(actionEvent -> toggleAI());
        loginScreenView.getToggleAI2().setOnAction(actionEvent -> toggleAI());
        loginScreenView.getToggleAI3().setOnAction(actionEvent -> toggleAI());
        loginScreenView.getToggleAI4().setOnAction(actionEvent -> toggleAI());

        loginScreenView.getStartButton().setOnAction(actionEvent -> {
            if (!participants.isEmpty()){
                BoardView boardView = new BoardView();
                loginScreenView.getScene().setRoot(boardView);

                GameSession gameSession = new GameSession(participants);
                Dice dice = new Dice();
                Board board = new Board();

                GamePresenter gamePresenter = new GamePresenter(boardView,gameSession, dice, board);
                boardView.getScene().getWindow();
            }
        });

    }
    public void toggleAI(){
        //////AI
    }
}
