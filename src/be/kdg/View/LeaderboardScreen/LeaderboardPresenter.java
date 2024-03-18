package be.kdg.View.LeaderboardScreen;

import be.kdg.database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.SQLException;
import java.util.List;

public class LeaderboardPresenter {
    LeaderboardView leaderboardView;
    private final ObservableList<PlayerViewModel> players;

    public LeaderboardPresenter(LeaderboardView leaderboardView) {
        this.leaderboardView = leaderboardView;
        players = FXCollections.observableArrayList();
        fetchPlayersFromDatabase();
    }

    private void fetchPlayersFromDatabase() {
        try {
            List<DBConnection.Player> playerList = DBConnection.fetchDataFromDatabase();
            players.clear(); // Clear existing players before adding new ones
            for (DBConnection.Player player : playerList) {
                players.add(new PlayerViewModel(player.getName(), player.getRank()));
            }
        } catch (SQLException e) {
            // Handle DB exceptions
            e.printStackTrace();
        }
    }

    public ObservableList<PlayerViewModel> getPlayers() {
        return players;
    }
}




