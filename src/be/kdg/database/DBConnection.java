package be.kdg.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBConnection {
    // Your connection details here
    private static final String URL = "jdbc:postgresql://10.134.178.14:5432/game";
    private static final String USERNAME = "game";
    private static final String PASSWORD = "7sur7";
/*
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
*/
    public void closeConnection(Connection conn) {
        try {
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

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

    public static List<Player> fetchDataFromDatabase() throws SQLException {
        List<Player> players = new ArrayList<>();

        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            connection = getConnection();
            String query = "SELECT player_name, rank FROM player ORDER BY rank";
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String name = resultSet.getString("player_name");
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

