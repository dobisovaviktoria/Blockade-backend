package be.kdg.View.LeaderboardScreen;

import be.kdg.View.GraphScreen.GraphScreenPresenter;
import be.kdg.View.GraphScreen.GraphScreenView;
import be.kdg.View.OutliersScreen.OutliersGraphPresenter;
import be.kdg.View.OutliersScreen.OutliersGraphView;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryPresenter;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.effect.DropShadow;

import java.sql.SQLException;
import java.util.List;

public class LeaderboardPresenter {
    LeaderboardView leaderboardView;
    private final ObservableList<PlayerViewModel> players;

    public LeaderboardPresenter(LeaderboardView leaderboardView) {
        this.leaderboardView = leaderboardView;
        players = FXCollections.observableArrayList();
        fetchPlayersFromDatabase();
        addEventHandlers();
    }

    /**
     * Fetches players from the database and populates the players ObservableList.
     * If there's an SQLException, it prints the stack trace.
     */
    public void fetchPlayersFromDatabase() {
        try {
            // Fetch all players from the database
            List<DBConnection.Player> playerList = DBConnection.fetchDataFromDatabase();

            // Clear the existing players list before adding new ones
            players.clear();

            // Iterate over the list of players and create PlayerViewModel for each
            for (DBConnection.Player player : playerList) {
                // Create a new PlayerViewModel with the player's name and id
                players.add(new PlayerViewModel(player.getName(), player.getId()));
            }
        } catch (SQLException e) {
            // If there's an SQLException, print the stack trace
            e.printStackTrace();
        }
    }
    public void addEventHandlers(){
        leaderboardView.getGoBackButton().setOnMouseClicked(e -> {
            StartScreenView startScreenView = new StartScreenView();
            leaderboardView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });

        leaderboardView.getShowGraphButton().setOnAction(e -> {
            GraphScreenView graphScreenView = new GraphScreenView();
            leaderboardView.getScene().setRoot(graphScreenView);
            try {
                GraphScreenPresenter graphScreenPresenter = new GraphScreenPresenter(graphScreenView);
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            graphScreenView.getScene().getWindow().sizeToScene();
        });

        leaderboardView.getShowOutlierGraph().setOnAction(e -> {
            OutliersGraphView outliersGraphView = new OutliersGraphView();
            leaderboardView.getScene().setRoot(outliersGraphView);
            OutliersGraphPresenter outliersGraphPresenter = new OutliersGraphPresenter(outliersGraphView);
            outliersGraphView.getScene().getWindow().sizeToScene();
        });

        leaderboardView.getShowPlayerHistoryButton().setOnAction(actionEvent -> {
            PlayerHistoryView playerHistoryView = new PlayerHistoryView();
            leaderboardView.getScene().setRoot(playerHistoryView);
            PlayerHistoryPresenter playerHistoryPresenter= new PlayerHistoryPresenter(playerHistoryView);
            playerHistoryView.getScene().getWindow();

        });

        leaderboardView.getFilterButton().setOnAction(event -> {
            leaderboardView.getLeaderboardGrid().getChildren().clear();
            leaderboardView.leaderboardTitles(leaderboardView.getLeaderboardGrid());
            String selected = leaderboardView.getFilterBox().getValue();
            leaderboardView.setSelectedFilter(selected);
            try {
                leaderboardView.fetchDatabaseLeaderBoard(leaderboardView.getSelectedFilter(), leaderboardView.getFilterOptions());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            leaderboardView.setSelectedFilter(null);
        });

        //mouse entered+ exited
        leaderboardView.getGoBackButton().setOnMouseEntered(e -> leaderboardView.getGoBackButton().setEffect(new DropShadow()));
        leaderboardView.getGoBackButton().setOnAction(e -> leaderboardView.getGoBackButton().setEffect(null));

        leaderboardView.getShowGraphButton().setOnMouseEntered(e -> leaderboardView.getShowGraphButton().setEffect(new DropShadow()));
        leaderboardView.getShowGraphButton().setOnMouseExited(e -> leaderboardView.getShowGraphButton().setEffect(null));

        leaderboardView.getShowPlayerHistoryButton().setOnMouseEntered(e -> leaderboardView.getShowPlayerHistoryButton().setEffect(new DropShadow()));
        leaderboardView.getShowPlayerHistoryButton().setOnMouseExited(e -> leaderboardView.getShowPlayerHistoryButton().setEffect(null));

        leaderboardView.getFilterButton().setOnMouseEntered(e -> leaderboardView.getFilterButton().setEffect(new DropShadow()));
        leaderboardView.getFilterButton().setOnMouseExited(e -> leaderboardView.getFilterButton().setEffect(null));
    }

    public ObservableList<PlayerViewModel> getPlayers() {
        return players;
    }
}





