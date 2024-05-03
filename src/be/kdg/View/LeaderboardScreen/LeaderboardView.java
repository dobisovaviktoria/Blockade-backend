package be.kdg.View.LeaderboardScreen;

import be.kdg.Main;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryView;
import be.kdg.database.DBConnection;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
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
import java.util.ArrayList;
import java.util.List;

public class LeaderboardView extends BorderPane {

    private Button goBackButton;
    private Button showGraphButton;
    private Button showPlayerHistoryButton;
    private Button showOutlierGraph;
    private GridPane leaderboardGrid;
    private ComboBox<String> filterBox;
    private Button filterButton;
    private String selectedFilter;

    private final List<String> filterOptions = new ArrayList<>(List.of("Player", "Wins", "Percentage of Games Won", "Avg # of Moves", "Avg duration per move"));;
    Font font = Font.font("Arial", FontWeight.BOLD, 20);
    Font font2 = Font.font("Arial", 14);

    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 15px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 18px;
                -fx-background-radius: 18px;
            """;


    public LeaderboardView() throws SQLException {
        initialiseNodes();
        layoutNodes();

    }

    public void initialiseNodes() throws SQLException {
        goBackButton = new Button("Go back");
        goBackButton.setStyle(buttonStyle);

        showGraphButton = new Button("Show Winner Graph");
        showGraphButton.setStyle(buttonStyle);

        showOutlierGraph = new Button("Show Outlier Graph");
        showOutlierGraph.setStyle(buttonStyle);

        showPlayerHistoryButton = new Button("Show Player History");
        showPlayerHistoryButton.setStyle(buttonStyle);

        filterButton = new Button("Filter");
        filterButton.setStyle(buttonStyle);

        filterBox = new ComboBox<>();
        filterBox.setStyle(buttonStyle);

        leaderboardGrid = new GridPane();
        leaderboardGrid.setAlignment(Pos.CENTER);
        leaderboardGrid.setHgap(Main.screenWidth*0.005);
        leaderboardGrid.setVgap(Main.screenHeight*0.002);

        leaderboardTitles(leaderboardGrid);
        filterBox.setItems(FXCollections.observableArrayList(filterOptions));

        // Fetch database data:
        fetchDatabase(selectedFilter, filterOptions);

        setBackground(new Background(new BackgroundImage(
                new javafx.scene.image.Image("img/leaderboard/leaderboardbg.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth, Main.screenHeight, false, false,
                false, false))));
    }

    public void layoutNodes() {
        HBox top = new HBox();
        HBox filter = new HBox(1);
        filter.getChildren().addAll(filterBox, filterButton);
        filter.setAlignment(Pos.CENTER_RIGHT);
        HBox.setHgrow(filter, Priority.ALWAYS);

        top.getChildren().addAll(goBackButton, filter);
        top.setPadding(new Insets(2));
        setTop(top);
        setCenter(leaderboardGrid);

        HBox bottom = new HBox();
        bottom.getChildren().addAll(showOutlierGraph, showGraphButton,showPlayerHistoryButton);
        setBottom(bottom);
        bottom.setAlignment(Pos.BOTTOM_CENTER);
        bottom.setSpacing(Main.screenWidth*0.01);


        setMargin(goBackButton, new Insets(10, 0, 10, 10));
        setMargin(showGraphButton, new Insets(10, 10, 10, 0));
        setMargin(showPlayerHistoryButton, new Insets(10, 10, 10, 0));
    }

    /**
     * Fetches the leaderboard data from the database and populates the leaderboard grid.
     *
     * @param selectedFilter   The selected filter option.
     * @param filterOptions    The list of available filter options.
     * @throws SQLException   If there is an error executing the SQL query.
     */
    public void fetchDatabase(String selectedFilter, List<String> filterOptions) throws SQLException {
        String orderByClause;
        if (selectedFilter == null || selectedFilter.isEmpty() || selectedFilter.isBlank()){
            orderByClause = "ORDER BY " + 4 + " DESC ";
        } else {
            if (filterOptions.indexOf(selectedFilter)+1 == 1){
                orderByClause = "ORDER BY " + (filterOptions.indexOf(selectedFilter)+1) + " ASC ";
            } else if (filterOptions.indexOf(selectedFilter)+1 == 2){
                orderByClause = "ORDER BY " + (filterOptions.indexOf(selectedFilter)+1) + " DESC ";
            } else if (filterOptions.indexOf(selectedFilter)+1 == 3) {
                orderByClause = "ORDER BY " + (filterOptions.indexOf(selectedFilter)+2) + " DESC ";
            } else {
                orderByClause = "ORDER BY " + (filterOptions.indexOf(selectedFilter)+2) + " ASC ";
            }
        }

        DBConnection dbConnection = new DBConnection();
        Connection conn = dbConnection.getConnection();
        try {
            String query = "SELECT distinct player.player_name, player.number_of_wins, player.number_of_losses, number_of_wins/(number_of_wins+number_of_losses)*100, AVG(move_counts.num_moves) AS avg_moves_per_game, avg(moves.move_duration) as avg_move_duration " +
                    "FROM player " +
                    "JOIN moves on player.id = moves.player_id " +
                    "JOIN ("+
                    "SELECT game_id, player_id, COUNT(player_id) AS num_moves "+
                    "FROM moves "+
                    "GROUP BY game_id, player_id "+
                    ") AS move_counts ON moves.game_id = move_counts.game_id AND moves.player_id = move_counts.player_id "+
                    "GROUP BY player_name, number_of_wins, player.number_of_losses, number_of_wins/(number_of_wins+number_of_losses)*100 " +
                    orderByClause +
                    "FETCH FIRST 20 ROWS ONLY";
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
    }

    /**
     * Adds column titles to the leaderboard grid.
     *
     * @param leaderboardGrid The GridPane to add the titles to.
     */
    public void leaderboardTitles(GridPane leaderboardGrid){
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
    }
    Button getGoBackButton() {
        return goBackButton;
    }

    public Button getShowGraphButton() {
        return showGraphButton;
    }

    public ComboBox<String> getFilterBox() {
        return filterBox;
    }

    public Button getFilterButton() {
        return filterButton;
    }

    public String getSelectedFilter() {
        return selectedFilter;
    }

    public void setSelectedFilter(String selectedFilter) {
        this.selectedFilter = selectedFilter;
    }

    public List<String> getFilterOptions() {
        return filterOptions;
    }

    public GridPane getLeaderboardGrid() {
        return leaderboardGrid;
    }

    public void setLeaderboardGrid(GridPane leaderboardGrid) {
        this.leaderboardGrid = leaderboardGrid;
    }

    public Button getShowPlayerHistoryButton() {
        return showPlayerHistoryButton;
    }

    public Button getShowOutlierGraph() {
        return showOutlierGraph;
    }
}
