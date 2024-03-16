package be.kdg.View.LeaderboardView;

import be.kdg.View.LeaderboardView.PlayerViewModel;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LeaderboardView {
    private Stage stage;
    private LeaderboardPresenter presenter;

    public LeaderboardView(Stage stage, LeaderboardPresenter presenter) {
        this.stage = stage;
        this.presenter = presenter;
    }
    public void show() {
        //layout container with padding:
        VBox leaderboardBox = new VBox();
        leaderboardBox.setSpacing(10);

        Label titleLabel = new Label("Leaderboard");
        titleLabel.setStyle("-fx-font-size: 25px; -fx-font-weight: normal;");
        leaderboardBox.getChildren().add(titleLabel);

        for (PlayerViewModel player : presenter.getPlayers()) {
            leaderboardBox.getChildren().add(createPlayerEntry(player));
        }

        Scene scene = new Scene(leaderboardBox, 300, 400);

        stage.setTitle("Leaderboard");
        stage.setScene(scene);
        stage.show();
    }

    //VBox containing labels for the player's name and score,
    // styled with a font size of 18 pixels, and returns it:
    private VBox createPlayerEntry(PlayerViewModel player) {
        VBox playerEntry = new VBox();
        playerEntry.setSpacing(5);

        Label nameLabel = new Label(player.getName());
        nameLabel.setStyle("-fx-font-size: 18px;");
        playerEntry.getChildren().add(nameLabel);

        Label scoreLabel = new Label("Score: " + player.getScore());
        scoreLabel.setStyle("-fx-font-size: 18px;");
        playerEntry.getChildren().add(scoreLabel);

        return playerEntry;
    }
}




