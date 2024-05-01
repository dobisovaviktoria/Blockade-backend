package be.kdg.View.LoginScreen;


import be.kdg.Model.*;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.database.DBOperations;
import javafx.scene.input.KeyCode;

import java.util.ArrayList;
import java.util.Objects;

public class LoginScreenPresenter {
    LoginScreenView loginScreenView = new LoginScreenView();
    ArrayList<Participant> participants = new ArrayList<>();

    public LoginScreenPresenter( LoginScreenView loginScreenView) {
        loginScreenView.getGoBackButton().setOnAction(actionEvent -> {
            StartScreenView startScreenView= new StartScreenView();
            loginScreenView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter= new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });

        //FILL OUT THE NAME 1 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName1().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player1Name = loginScreenView.getName1().getText();
                Player redParticipant = new Player(player1Name, Colors.RED);
                if (DBOperations.retrievePlayer(player1Name) != null){
                    redParticipant.setWins(Objects.requireNonNull(DBOperations.retrievePlayer(player1Name)).getWins());
                    redParticipant.setLosses(Objects.requireNonNull(DBOperations.retrievePlayer(player1Name)).getLosses());
                    redParticipant.setId(Objects.requireNonNull(DBOperations.retrievePlayer(player1Name)).getId());

                } else {
                    redParticipant.setId(DBOperations.retrieveLastPlayerId()+1);
                }
                participants.add(redParticipant);
                loginScreenView.getName1().clear();
            }
        });
        //FILL OUT THE NAME 2 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName2().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player2Name = loginScreenView.getName2().getText();
                Player greenParticipant = new Player(player2Name, Colors.GREEN);
                if (DBOperations.retrievePlayer(player2Name) != null){
                    greenParticipant.setWins(Objects.requireNonNull(DBOperations.retrievePlayer(player2Name)).getWins());
                    greenParticipant.setLosses(Objects.requireNonNull(DBOperations.retrievePlayer(player2Name)).getLosses());
                    greenParticipant.setId(Objects.requireNonNull(DBOperations.retrievePlayer(player2Name)).getId());

                } else {
                    greenParticipant.setId(DBOperations.retrieveLastPlayerId()+2);
                }
                participants.add(greenParticipant);
                loginScreenView.getName2().clear();
            }
        });
        //FILL OUT THE NAME 3 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName3().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player3Name = loginScreenView.getName3().getText();
                Player yellowParticipant = new Player(player3Name, Colors.YELLOW);
                if (DBOperations.retrievePlayer(player3Name) != null){
                    yellowParticipant.setWins(Objects.requireNonNull(DBOperations.retrievePlayer(player3Name)).getWins());
                    yellowParticipant.setLosses(Objects.requireNonNull(DBOperations.retrievePlayer(player3Name)).getLosses());
                    yellowParticipant.setId(Objects.requireNonNull(DBOperations.retrievePlayer(player3Name)).getId());

                } else {
                    yellowParticipant.setId(DBOperations.retrieveLastPlayerId()+3);
                }
                participants.add(yellowParticipant);
                loginScreenView.getName3().clear();
            }
        });
        //FILL OUT THE NAME 4  + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName4().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player4Name = loginScreenView.getName4().getText();
                Player blueParticipant = new Player(player4Name, Colors.BLUE);
                if (DBOperations.retrievePlayer(player4Name) != null){
                    blueParticipant.setWins(Objects.requireNonNull(DBOperations.retrievePlayer(player4Name)).getWins());
                    blueParticipant.setLosses(Objects.requireNonNull(DBOperations.retrievePlayer(player4Name)).getLosses());
                    blueParticipant.setId(Objects.requireNonNull(DBOperations.retrievePlayer(player4Name)).getId());

                } else {
                    blueParticipant.setId(DBOperations.retrieveLastPlayerId()+4);
                }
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

                Board board = new Board();
                BoardView boardView = new BoardView(board);
                loginScreenView.getScene().setRoot(boardView);

                GameSession gameSession = new GameSession(participants);
                gameSession.setId(DBOperations.retrieveLastGameId()+1);
                Dice dice = gameSession.getDice();

                GamePresenter gamePresenter = new GamePresenter(boardView,gameSession, dice, board);
                boardView.getScene().getWindow();
            }
        });

    }
    public void toggleAI(){
        //////AI
    }
}
