package be.kdg.View.LeaderboardView;

import be.kdg.database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.SQLException;
import java.util.List;

public class LeaderboardPresenter {
    private ObservableList<PlayerViewModel> players;

    public LeaderboardPresenter() {
        players = FXCollections.observableArrayList();
        fetchPlayersFromDatabase();
    }

    private void fetchPlayersFromDatabase() {
        List<DBConnection.Player> playerList = DBConnection.fetchDataFromDatabase();
        for (DBConnection.Player player : playerList) {
            players.add(new PlayerViewModel(player.getName(), player.getRank()));
        }
    }

    public ObservableList<PlayerViewModel> getPlayers() {
        return players;
    }
}


