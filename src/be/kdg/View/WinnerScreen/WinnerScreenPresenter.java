package be.kdg.View.WinnerScreen;

import be.kdg.Model.GameSession;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.LeaderboardView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.WindowEvent;

import java.sql.SQLException;

public class WinnerScreenPresenter {
   private WinnerScreenView winnerScreenView;
   private GameSession gameSession;
    private Alert alert;


    public WinnerScreenPresenter( WinnerScreenView winnerScreenView,GameSession gameSession){
        this.winnerScreenView= winnerScreenView;
        this.gameSession = gameSession;
        addEventHandlers();
        updateView();
    }



    private void addEventHandlers() {
        winnerScreenView.getPlayAgainButton().setOnAction(actionEvent -> {
            StartScreenView startScreenView = new StartScreenView();
            winnerScreenView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter= new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });

        winnerScreenView.getLeaderboardButtton().setOnAction(e -> {
            LeaderboardView leaderboardView = null;
            try {
                leaderboardView = new LeaderboardView();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            winnerScreenView.getScene().setRoot(leaderboardView);
            LeaderboardPresenter leaderboardPresenter = new LeaderboardPresenter(leaderboardView);
            leaderboardView.getScene().getWindow();
        });

        ////////////////////**********CLOSE THE WINDOW**********/////////////////////////
        if (winnerScreenView.getScene() != null && winnerScreenView.getScene().getWindow() != null) {
            winnerScreenView.getScene().getWindow().setOnCloseRequest(wEvent -> closeApplication(wEvent));
        }

    }

    private void updateView() {
        winnerScreenView.getWinnerName().setText(gameSession.getWinner());
    }

    private void closeApplication(WindowEvent event ) {
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText("Opps! ");
        alert.setContentText("DO YOU REALLY WANT TO LEAVE THE GAME?");
        alert.getButtonTypes().clear();
        ButtonType no = new ButtonType("NO!");
        ButtonType yes = new ButtonType("YES!");
        alert.getButtonTypes().addAll(no, yes);
        alert.showAndWait();
        if (alert.getResult() == null || alert.getResult().equals(no)) {
            event.consume();
        }
    }
}
