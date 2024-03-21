package be.kdg.View.GraphScreen;

import be.kdg.Model.Participant;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.PlayerViewModel;
import be.kdg.database.DBConnection;
import javafx.scene.chart.XYChart;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import be.kdg.Model.Player;
import be.kdg.Leaderboard;

public class GraphScreenPresenter {
   private GraphScreenView graphScreenView;

    public GraphScreenPresenter(GraphScreenView graphScreenView) {
        this.graphScreenView = graphScreenView;
        addEventHandlers();
        updateView();
    }

    private void updateView() {
        Map<Integer, Player> players = Leaderboard.getPlayers();


//        public void fetchPlayersFromDatabase() {
//            try {
//                List<DBConnection.Player> playerList = DBConnection.fetchDataFromDatabase();
//                players.clear(); // Clear existing players before adding new ones
//                for (DBConnection.Player player : playerList) {
//                    players.put(player.g, player.getRank()));
//                }
//            } catch (SQLException e) {
//                // Handle DB exceptions
//                e.printStackTrace();
//            }
//        }
//        // Create new data series
     XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
//////        dataSeries.setName("Wins");

      // Get players and their wins from the leaderboard


//        // Populate data series with player names and wins
//        for (Player player : players.values()) {
//            dataSeries.getData().add(new XYChart.Data<>(player.getName(), Leaderboard.getTimesWon(String.valueOf(player.getId()))));
//        }

        // Add data series to the chart
        graphScreenView.getBarChart().getData().add(dataSeries);

        // Set x-axis label
        graphScreenView.getBarChart().getXAxis().setLabel("Player");

        // Set y-axis label
        graphScreenView.getBarChart().getYAxis().setLabel("Wins");
    }

    private void addEventHandlers() {
        
    }
}
