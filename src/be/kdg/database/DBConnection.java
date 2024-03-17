package be.kdg.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBConnection {
    // Your connection details here
    private static final String URL = "jdbc:postgresql://localhost:5432/blockade14";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "Student_1234";

    public void closeConnection(Connection conn) {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }


    // Define a Player class representing a player retrieved from the database
    public static class Player {
        private final String name;
        private final String rank;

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

    //getConnection method

    public static List<Player> fetchDataFromDatabase() throws SQLException {
        List<Player> players = new ArrayList<>();

        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "SELECT name, rank FROM players ORDER BY rank";
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String rank = resultSet.getString("rank");
                players.add(new Player(name, rank));
            }
        } finally {
            // Close resources in a final block to ensure they are always closed
            if (resultSet != null) {
                resultSet.close();
            }
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        }

        return players;
    }
}
