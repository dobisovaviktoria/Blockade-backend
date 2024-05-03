package be.kdg.View.GraphScreen;


import be.kdg.Main;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.LeaderboardView;
import be.kdg.database.DBConnection;
import javafx.scene.chart.XYChart;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class GraphScreenPresenter {
   private GraphScreenView graphScreenView;

    public GraphScreenPresenter(GraphScreenView graphScreenView) throws SQLException {
        this.graphScreenView = graphScreenView;
        addEventHandlers();
        updateView();
    }

    /**
     * Updates the view with the top 10 players with the most wins from the database.
     * The data is displayed in a bar chart.
     *
     * @throws SQLException if there is an error fetching data from the database
     */
    private void updateView() throws SQLException {
        Map<String, Integer> playerPlusWin = new LinkedHashMap<>();

        // Fetch database data:
        DBConnection dbConnection = new DBConnection();
        Connection conn = dbConnection.getConnection();
        try {
            String query = "SELECT player_name, number_of_wins FROM player ORDER BY number_of_wins DESC FETCH FIRST 10 ROWS ONLY";
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String playerName = resultSet.getString("player_name");
                int win = resultSet.getInt("number_of_wins");

                playerPlusWin.put(playerName, win);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            dbConnection.closeConnection(conn);
        }

        // Create new data series
        XYChart.Series<String, Number> dataSeries = new XYChart.Series<>();
        dataSeries.setName("Wins");

        for (Map.Entry<String, Integer> entry : playerPlusWin.entrySet()) {
            String name = entry.getKey();
            Integer wins = entry.getValue();
            dataSeries.getData().add(new XYChart.Data<>(name, wins));
        }

        // Add data series to the chart
        graphScreenView.getBarChart().getData().add(dataSeries);

        // Set x-axis label
        graphScreenView.getBarChart().getXAxis().setLabel("Player");

        // Set y-axis label
        graphScreenView.getBarChart().getYAxis().setLabel("Wins");
    }

    /**
     * This method adds event handlers to the goBackButton.
     * When the button is clicked, it changes the scene root to the leaderboardView,
     * sets the height and width of the leaderboardView's scene window,
     * and creates a new LeaderboardPresenter.
     */
    private void addEventHandlers() {
        graphScreenView.getGoBackButton().setOnAction(e -> {
            LeaderboardView leaderboardView = null;
            try {
                leaderboardView = new LeaderboardView();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            graphScreenView.getScene().setRoot(leaderboardView);
            LeaderboardPresenter leaderboardPresenter = new LeaderboardPresenter(leaderboardView);
            leaderboardView.getScene().getWindow().setHeight(Main.screenHeight);
            leaderboardView.getScene().getWindow().setWidth(Main.screenWidth-180);
        });
    }
}
