package be.kdg.View.WinnerScreen;

import be.kdg.Main;
import be.kdg.Model.AIOpponent;
import be.kdg.Model.GameSession;
import be.kdg.Model.Player;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.LeaderboardView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.database.DBOperations;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import java.sql.SQLException;
import java.text.DecimalFormat;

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
            startScreenView.getScene().getWindow().setHeight(Main.screenHeight);
            startScreenView.getScene().getWindow().setWidth(Main.screenWidth);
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
            leaderboardView.getScene().getWindow().setHeight(Main.screenHeight);
            leaderboardView.getScene().getWindow().setWidth(Main.screenWidth);
        });
            winnerScreenView.getExitButton().setOnAction(actionEvent -> closeApplication(actionEvent));


    }

    private void updateView() {
      winnerScreenView.getWinnerName().setText(gameSession.getWinner());
      winnerScreenView.getDuration().setText("" + gameSession.getDuration());

        VBox column = new VBox(Main.screenWidth*0.05);
        HBox table = new HBox(Main.screenWidth*0.05);

        Text empty = new Text("");
        empty.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));
        Text totalMoves = new Text("Total moves");
        totalMoves.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));
        Text avgMoveDuration = new Text("Avg Move Duration");
        avgMoveDuration.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));

        column.getChildren().addAll(empty, totalMoves, avgMoveDuration);
        table.getChildren().add(column);
        column = new VBox(Main.screenWidth*0.05);

        for (int i = 0; i < gameSession.getPlayers().size(); i++) {
            if (!(gameSession.getPlayers().get(i) instanceof AIOpponent)){
                Player player = (Player) gameSession.getPlayers().get(i);
                Text name = new Text(player.getName());
                name.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));
                column.getChildren().add(name);
                Text moves = new Text("" + (int) player.getNumberOfMoves());
                moves.setFont(Font.font("Comic Sans MS", Main.screenWidth*0.025));
                column.getChildren().add(moves);
                DecimalFormat df = new DecimalFormat("#.##");
                Text moveDuration = new Text(df.format(DBOperations.retrieveAverageDuration(gameSession, player)));
                moveDuration.setFont(Font.font("Comic Sans MS", Main.screenWidth*0.025));

                column.getChildren().add(moveDuration);
                table.getChildren().add(column);
                column = new VBox(Main.screenWidth*0.05);
            }
        }
        winnerScreenView.setCenter(table);
        WinnerScreenView.setMargin(table, new Insets(Main.screenWidth*0.05));
    }

    /**
     * Handles the event when the application window is closed.
     *
     * @param event The WindowEvent triggered by the window close action.
     */
    private void closeApplication(ActionEvent event ) {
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
        else if (alert.getResult().equals(yes)) {
            Platform.exit();
    }
}

}
