package be.kdg.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DBConnection {

    // JDBC URL, username, and password of PostgreSQL server
    private static final String url = "jdbc:postgresql://localhost:5432/blockade14";
    private static final String user = "postgres";
    private static final String password = "Student_1234";

    // Load PostgreSQL JDBC Driver
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Establish a connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        launch(args);
    }

    private static void launch(String[] args) {
    }

    public static List<Player> fetchDataFromDatabase() {
        List<Player> players = new ArrayList<>();
        try (Connection connection = getConnection()) {
            // Query to fetch player data
            String query = "SELECT player_name, rank FROM player ORDER BY rank";

            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    String playerName = resultSet.getString("player_name");
                    String rank = resultSet.getString("rank");
                    players.add(new Player(playerName, rank));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return players;
    }

    public static class Player {
        private String name;
        private String rank;

        public Player(String name, String rank) {
            this.name = name;
            this.rank = rank;
        }

        public String getName() {
            return name;
        }

        public String getRank() {
            return rank;
        }
    }
}
