package be.kdg.View.LeaderboardScreen;

import be.kdg.Model.Constants;
import be.kdg.database.DBConnection;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LeaderboardView extends BorderPane {
    Button goBackButton;
    VBox leaderboardBox;
    Font font = Font.font("Arial", FontWeight.BOLD, 20);
    Font font2 = Font.font("Arial", 14);

    public LeaderboardView() throws SQLException {
        initialiseNodes();
        layoutNodes();
    }

    public void initialiseNodes() throws SQLException {
        goBackButton = new Button("Go back");
        goBackButton.setStyle("-fx-background-color: #9CC993; -fx-text-fill: black;");
        goBackButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        goBackButton.setPadding(new Insets(8, 15, 8, 15));
        goBackButton.setOnMouseEntered(e -> goBackButton.setEffect(new DropShadow()));
        goBackButton.setOnMouseExited(e -> goBackButton.setEffect(null));

        leaderboardBox = new VBox(10);
        leaderboardBox.setAlignment(Pos.CENTER);

        // Fetch database data:
        DBConnection dbConnection = new DBConnection();
        Connection conn = dbConnection.getConnection();
        try {
            String query = "SELECT player_name, percentage_of_games_won FROM player ORDER BY percentage_of_games_won DESC";
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            int rank = 1;
            while (resultSet.next()) {
                String playerName = resultSet.getString("player_name");
                int percentageWon = resultSet.getInt("percentage_of_games_won");
                Text playerText = new Text(rank + ". " + playerName + " - " + percentageWon + "%");
                playerText.setFont(font2);
                leaderboardBox.getChildren().add(playerText);
                rank++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            dbConnection.closeConnection(conn);
        }

        setBackground(new Background(new BackgroundImage(
                new javafx.scene.image.Image("img/leaderboard/wooden-human-standing-podium-with-ranking-winner-business-sport-competition-concept_50039-3224.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Constants.WIDTH, Constants.HEIGHT, false, false,
                false, false))));
    }

    public void layoutNodes() {
        setTop(goBackButton);
        setCenter(leaderboardBox);
        setMargin(goBackButton, new Insets(10, 0, 10, 10));
    }

    public Button getGoBackButton() {
        return goBackButton;
    }
}








