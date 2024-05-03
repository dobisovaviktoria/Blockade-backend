package be.kdg.View.LoginScreen;

import be.kdg.Model.*;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.database.DBOperations;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class LoginScreenPresenter {
    private LoginScreenView loginScreenView;
    private ArrayList<Participant> participants = new ArrayList<>();
    private Map<TextField, Boolean> isAIToggle = new HashMap<>();

    public LoginScreenPresenter(LoginScreenView loginScreenView) {
        this.loginScreenView = loginScreenView;
        setupEventHandlers();
    }

    private void setupEventHandlers() {
        // Handling Enter key press for all player text fields
        setupPlayer(loginScreenView.getName1(), loginScreenView.getToggleAI1(), Colors.RED);
        setupPlayer(loginScreenView.getName2(), loginScreenView.getToggleAI2(), Colors.GREEN);
        setupPlayer(loginScreenView.getName3(), loginScreenView.getToggleAI3(), Colors.YELLOW);
        setupPlayer(loginScreenView.getName4(), loginScreenView.getToggleAI4(), Colors.BLUE);

        loginScreenView.getGoBackButton().setOnAction(event -> goBack());
        loginScreenView.getStartButton().setOnAction(event -> startGame(event));
    }

    private void setupPlayer(TextField playerNameField, Button toggleButton, Colors playerColor) {
        playerNameField.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                String name = playerNameField.getText().trim();
                if (!name.isEmpty()) {
                    boolean isAI = isAIToggle.getOrDefault(playerNameField, false);
                    Participant participant = isAI ? new AIOpponent(playerColor) : new Player(name, playerColor);
                    if (!(participant instanceof AIOpponent)){
                        Player player = (Player) participant;
                        if (DBOperations.retrievePlayer(player.getName()) != null){
                            player.setWins(Objects.requireNonNull(DBOperations.retrievePlayer(player.getName())).getWins());
                            player.setLosses(Objects.requireNonNull(DBOperations.retrievePlayer(player.getName())).getLosses());
                            player.setId(Objects.requireNonNull(DBOperations.retrievePlayer(player.getName())).getId());

                        } else {
                            player.setId(DBOperations.retrieveLastPlayerId()+1);
                        }
                    }
                    participants.add(participant);
                    playerNameField.clear(); // Clear the text field after adding participant
                }
            }
        });
        toggleButton.setOnAction(event -> {
            boolean currentToggleState = isAIToggle.getOrDefault(playerNameField, false);
            isAIToggle.put(playerNameField, !currentToggleState);
            toggleButton.setText(currentToggleState ? "Player" : "AI"); // Correctly update toggle button text based on the new state
        });
    }

    private void goBack() {
        StartScreenView startScreenView = new StartScreenView();
        loginScreenView.getScene().setRoot(startScreenView);
        StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
        startScreenView.getScene().getWindow();
    }

    private void startGame(javafx.event.ActionEvent event) {
        if (!participants.isEmpty()) {
            Board board = new Board();
            BoardView boardView = new BoardView(board);
            loginScreenView.getScene().setRoot(boardView); // Transition to the game board view

            GameSession gameSession = new GameSession(participants);
            gameSession.setId(DBOperations.retrieveLastGameId()+1);
            Dice dice = gameSession.getDice();

            GamePresenter gamePresenter = new GamePresenter(boardView, gameSession, dice, board);
            boardView.getScene().getWindow(); // Ensures that the game window is displayed
        }
    }
}