package be.kdg.View.PlayerHistoryScreen;
import be.kdg.database.DBConnection;
import be.kdg.database.DBOperations;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class PlayerHistoryPresenter {

    private PlayerHistoryView playerHistoryView;
    private ObservableList<List<String>> playerHistories;

    public PlayerHistoryPresenter(PlayerHistoryView playerHistoryView) {
        this.playerHistoryView = playerHistoryView;
        this.playerHistories = FXCollections.observableArrayList();
        loadHistory();
        addEventHandlers();
    }

    private void addEventHandlers() {
    }


    private void loadHistory() {
        try {
            List<String[]> histories = fetchPlayerHistory();
            for (String[] history : histories) {
                playerHistories.add(Arrays.asList(history));
            }
            playerHistoryView.displayHistory(playerHistories);
        } catch (SQLException e) {
            e.printStackTrace();  // Or handle this more gracefully
        }
    }


    


    public List<String[]> fetchPlayerHistory() throws SQLException {
        String query = "SELECT g.game_id AS \"Game_Title\", " +
                "CAST(g.date_and_time AS time) AS \"Start_Time\", " +
                "(g.date_and_time + (g.duration * interval '1 second'))::time AS \"End_time\", " +
                "(g.duration / 60.0) AS \"Total_play_time\", " +
                "s.game_result AS \"End_result\", " +
                "s.number_of_moves AS \"Total_moves\", " +
                "s.avg_duration_per_move AS \"avg_duration_per_move\" " +
                "FROM game g " +
                "JOIN player_statistics_per_game s ON g.game_id = s.game_id " +
                "ORDER BY g.game_id;";
        List<String[]> historyData = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String[] data = {
                        resultSet.getString("Game_Title"),
                        resultSet.getString("Start_Time"),
                        resultSet.getString("End_time"),
                        String.valueOf(resultSet.getDouble("Total_play_time")),
                        resultSet.getString("End_result"),
                        String.valueOf(resultSet.getInt("Total_moves")),
                        String.valueOf(resultSet.getDouble("avg_duration_per_move"))
                };
                historyData.add(data);
            }
        }
        return historyData;
    }
}
