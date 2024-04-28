package be.kdg.View.LeaderboardScreen;

import be.kdg.Main;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryView;
import be.kdg.database.DBConnection;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;

public class LeaderboardView extends BorderPane {
    Button goBackButton;
    Button showGraphButton;
    Button showPlayerHistoryButton;
    GridPane leaderboardGrid;
    private Stage primaryStage;
    Font font = Font.font("Arial", FontWeight.BOLD, 20);
    Font font2 = Font.font("Arial", 14);

    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 20px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;


    public LeaderboardView() throws SQLException {
        initialiseNodes();
        layoutNodes();

    }

    public void initialiseNodes() throws SQLException {
        goBackButton = new Button("Go back");
        goBackButton.setStyle(buttonStyle);
        goBackButton.setOnMouseEntered(e -> goBackButton.setEffect(new DropShadow()));
        goBackButton.setOnMouseExited(e -> goBackButton.setEffect(null));

        showGraphButton = new Button("Show Graph");
        showGraphButton.setStyle(buttonStyle);
        showGraphButton.setOnMouseEntered(e -> showGraphButton.setEffect(new DropShadow()));
        showGraphButton.setOnMouseExited(e -> showGraphButton.setEffect(null));

        showPlayerHistoryButton = new Button("Show Player History");
        showPlayerHistoryButton.setStyle(buttonStyle);
        showPlayerHistoryButton.setOnMouseEntered(e -> showPlayerHistoryButton.setEffect(new DropShadow()));
        showPlayerHistoryButton.setOnMouseExited(e -> showPlayerHistoryButton.setEffect(null));
        showPlayerHistoryButton.setOnAction(event -> {
            // Should navigate to PlayerHistoryView
            Main.setScene(new PlayerHistoryView());
        });


        leaderboardGrid = new GridPane();
        leaderboardGrid.setAlignment(Pos.CENTER);
        leaderboardGrid.setHgap(20);
        leaderboardGrid.setVgap(10);

        // Add column titles
        Text rankTitle = new Text("Rank");
        Text playerTitle = new Text("Player");
        Text winsTitle = new Text("Wins");
        Text percentageTitle = new Text("Percentage of Games Won");
        Text avgNMoves = new Text ("Avg # of moves");
        Text durationTitle = new Text("Avg duration per turn/move");

        rankTitle.setFont(font);
        playerTitle.setFont(font);
        winsTitle.setFont(font);
        percentageTitle.setFont(font);
        durationTitle.setFont(font);
        avgNMoves.setFont(font);
        showPlayerHistoryButton.setFont(font);

        leaderboardGrid.addRow(0, rankTitle, playerTitle, winsTitle, percentageTitle, avgNMoves, durationTitle); // Fixed ordering of columns

        // Fetch database data:
        DBConnection dbConnection = new DBConnection();
        Connection conn = dbConnection.getConnection();
        try {
            String query = "SELECT distinct player.player_name, player.number_of_wins, player.number_of_losses, number_of_wins/(number_of_wins+number_of_losses)*100, avg(moves.move_duration) as avg_move_duration, AVG(move_counts.num_moves) AS avg_moves_per_game " +
                    "FROM player " +
                    "JOIN moves on player.id = moves.player_id " +
                    "JOIN ("+
                            "SELECT game_id, player_id, COUNT(player_id) AS num_moves "+
                            "FROM moves "+
                            "GROUP BY game_id, player_id "+
                    ") AS move_counts ON moves.game_id = move_counts.game_id AND moves.player_id = move_counts.player_id "+
                    "GROUP BY player_name, number_of_wins, player.number_of_losses, number_of_wins/(number_of_wins+number_of_losses)*100 " +
                    "ORDER BY number_of_wins/(number_of_wins+number_of_losses)*100 DESC FETCH FIRST 20 ROWS ONLY";
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            int rank = 1;
            while (resultSet.next()) {
                String playerName = resultSet.getString("player_name");
                int numberOfWins = resultSet.getInt("number_of_wins");
                int numberOfLosses = resultSet.getInt("number_of_losses");
                float percentageOfGamesWon = ((float)numberOfWins/(numberOfWins+numberOfLosses))*100;
                // Create a DecimalFormat object with one decimal place pattern
                DecimalFormat df = new DecimalFormat("#.##");

                String avg_nr_of_moves_per_won_game = df.format(resultSet.getDouble("avg_moves_per_game"));
                String avg_duration_per_move = df.format(resultSet.getDouble("avg_move_duration"));

                Text rankText = new Text(String.valueOf(rank));
                Text playerNameText = new Text(playerName);
                Text winsText = new Text(String.valueOf(numberOfWins));
                Text percentageText = new Text( df.format(percentageOfGamesWon)+ "%");
                Text movesText = new Text(avg_nr_of_moves_per_won_game);
                Text durationText = new Text(avg_duration_per_move);

                playerNameText.setFont(font2);
                winsText.setFont(font2);
                percentageText.setFont(font2);
                movesText.setFont(font2);
                durationText.setFont(font2);

                leaderboardGrid.addRow(rank, rankText, playerNameText, winsText, percentageText, movesText, durationText);
                rank++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            dbConnection.closeConnection(conn);
        }

        setBackground(new Background(new BackgroundImage(
                new javafx.scene.image.Image("img/leaderboard/leaderboardbg.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth, Main.screenHeight, false, false,
                false, false))));
    }

    public void layoutNodes() {
        setTop(goBackButton);
        setCenter(leaderboardGrid);
        setBottom(showGraphButton);
        setAlignment(showGraphButton, Pos.BOTTOM_RIGHT);
        setRight(showPlayerHistoryButton);


        setMargin(goBackButton, new Insets(10, 0, 10, 10));
        setMargin(showGraphButton, new Insets(10, 10, 10, 0));
    }

    Button getGoBackButton() {
        return goBackButton;
    }

    public Button getShowGraphButton() {
        return showGraphButton;
    }
}
