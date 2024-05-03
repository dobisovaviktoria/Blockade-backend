package be.kdg.View.PlayerHistoryScreen;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.LeaderboardView;
import be.kdg.database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlayerHistoryPresenter {
    private PlayerHistoryView playerHistoryView;
    private ObservableList<List<String>> playerHistories;

    public PlayerHistoryPresenter(PlayerHistoryView playerHistoryView) {
        this.playerHistoryView = playerHistoryView;
        this.playerHistories = FXCollections.observableArrayList();
        initializeViewData();
        addEventHandlers();
    }
    private void initializeViewData() {
        try {
            List<String> playerNames = fetchAllPlayerNames();
            playerHistoryView.setPlayerNames(FXCollections.observableArrayList(playerNames));
        } catch (SQLException e) {
            e.printStackTrace();  // Consider replacing with a logger
        }
    }

    private void addEventHandlers() {
        playerHistoryView.getFilterButton().setOnAction(event -> {
            String selectedPlayer = playerHistoryView.getPlayerNameComboBox().getValue();
            loadHistory(selectedPlayer);
        });

        playerHistoryView.getGoBackButton().setOnAction(actionEvent -> {
            LeaderboardView leaderboardView;
            try {
                leaderboardView = new LeaderboardView();
                LeaderboardPresenter leaderboardPresenter = new LeaderboardPresenter(leaderboardView);
                playerHistoryView.getScene().setRoot(leaderboardView);
            } catch (SQLException e) {
                throw new RuntimeException(e);  // Consider more specific error handling or logging
            }
        });
    }

    /**
     * Loads the player history for the given player name.
     *
     * @param playerName The name of the player.
     */
    public void loadHistory(String playerName) {
        if (playerName == null || playerName.isEmpty()) return;
        try {
            List<String[]> histories = fetchPlayerHistory(playerName);
            ObservableList<List<String>> formattedHistories = FXCollections.observableArrayList();
            histories.forEach(history -> formattedHistories.add(Arrays.asList(history)));
            playerHistoryView.displayHistory(formattedHistories);
        } catch (SQLException e) {
            e.printStackTrace();  // Consider replacing with a logger
        }
    }

    /**
     * Fetches the player history for a given player name.
     *
     * @param playerName The name of the player.
     * @return A list of arrays representing the player's history.
     * @throws SQLException If there's an error with the SQL query.
     */
    private List<String[]> fetchPlayerHistory(String playerName) throws SQLException {
        String query = """
        SELECT 
            g.game_id,
            g.date_and_time AS start_time,
            (g.date_and_time + INTERVAL '1 minute' * g.duration) AS end_time,
            g.duration,
            COUNT(m.move_id) AS number_of_moves,
            AVG(m.move_duration) AS avg_move_duration
        FROM 
            player p
        JOIN 
            moves m ON p.id = m.player_id
        JOIN 
            game g ON g.game_id = m.game_id
        WHERE
            p.player_name = ?
        GROUP BY 
            g.game_id, g.date_and_time, g.duration  -- Corrected GROUP BY clause
        ORDER BY 
            g.date_and_time DESC;
        """;

        List<String[]> historyData = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, playerName);  // Set playerName to filter results
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                DecimalFormat playTime = new DecimalFormat("#.##");
                DecimalFormat moveDuration = new DecimalFormat("#.##");
                String[] data = {
                        resultSet.getString("game_id"),
                        resultSet.getString("start_time"),
                        resultSet.getString("end_time"),
                        String.valueOf(resultSet.getInt("duration")),
                        String.valueOf(resultSet.getInt("number_of_moves")),
                        String.format("%.2f", resultSet.getDouble("avg_move_duration"))
                };
                historyData.add(data);
            }
        }
        return historyData;
    }

    /**
     * This method fetches all distinct player names from the database.
     *
     * @return A list of strings containing all distinct player names.
     * @throws SQLException If there's an error with the SQL query.
     */
    private List<String> fetchAllPlayerNames() throws SQLException {
        List<String> playerNames = new ArrayList<>();
        String query = "SELECT DISTINCT player_name FROM player ORDER BY player_name ASC;";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                playerNames.add(resultSet.getString("player_name"));
            }
        }
        return playerNames;
    }
}
