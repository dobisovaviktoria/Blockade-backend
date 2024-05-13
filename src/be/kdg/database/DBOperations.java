package be.kdg.database;

import be.kdg.Model.GameSession;
import be.kdg.Model.Player;
import be.kdg.Model.Timer;
import javafx.scene.chart.XYChart;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DBOperations {
    public static Player insertPlayer(Player databasePlayer) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        Player insertedPlayer = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();

            // Check if player already exists in the database
            String queryPlayer = "SELECT * FROM player WHERE player_name = ?";
            preparedStatement = connection.prepareStatement(queryPlayer);
            preparedStatement.setString(1, databasePlayer.getName());
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                // Player already exists, update the player's information
                String updateQuery = "UPDATE player SET number_of_wins = ?, number_of_losses = ?" +
                        " WHERE player_name = ?";
                preparedStatement = connection.prepareStatement(updateQuery);

                preparedStatement.setInt(1, databasePlayer.getWins());
                preparedStatement.setInt(2, databasePlayer.getLosses());
                preparedStatement.setString(3, databasePlayer.getName());
                preparedStatement.executeUpdate();

                // Fetch the updated player's information
                insertedPlayer = new Player(databasePlayer.getName());
                insertedPlayer.setId(resultSet.getInt("id"));
                insertedPlayer.setWins(databasePlayer.getWins());
                insertedPlayer.setLosses(databasePlayer.getLosses());
            } else {
                String sql = "insert into player (id, player_name, number_of_wins, number_of_losses) " +
                        "values (?, ?, ?, ?) returning *; ";
                preparedStatement = connection.prepareStatement(sql);

                // Set parameters for query
                preparedStatement.setInt(1, databasePlayer.getId());
                preparedStatement.setString(2, databasePlayer.getName());
                preparedStatement.setInt(3, databasePlayer.getWins());
                preparedStatement.setInt(4, databasePlayer.getLosses());

                //Execute the query
                resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    insertedPlayer = new Player(databasePlayer.getName());

                    insertedPlayer.setId(resultSet.getInt("id"));
                    insertedPlayer.setWins(resultSet.getInt("number_of_wins"));
                    insertedPlayer.setLosses(resultSet.getInt("number_of_losses"));

                    databasePlayer.setId(resultSet.getInt("id"));
                    databasePlayer.setWins(resultSet.getInt("number_of_wins"));
                    databasePlayer.setLosses(resultSet.getInt("number_of_losses"));

                    return insertedPlayer;
                }
            }
            return null;

        } catch (SQLException e) {
            //            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static GameSession insertGame(Player databasePlayer, GameSession gameSession) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        GameSession insertGamesession = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();
            String sql = "insert into game (game_id, winner, duration, date_and_time) " +
                    "values (?, ?, ?, ?) returning *; ";
            preparedStatement = connection.prepareStatement(sql);

            java.util.Date today = new java.util.Date();
            // Set parameters for query
            preparedStatement.setInt(1, gameSession.getId());
            preparedStatement.setString(2, databasePlayer.getName());
            preparedStatement.setInt(3, gameSession.getDuration());
            preparedStatement.setTimestamp(4, new Timestamp(today.getTime()));

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                insertGamesession = new GameSession(gameSession.getId(), gameSession.getDuration(), gameSession.getWinner());

                insertGamesession.setId(resultSet.getInt("game_id"));
                insertGamesession.setDuration(resultSet.getInt("duration"));
                insertGamesession.setWinner(resultSet.getString("winner"));

                return insertGamesession;
            }
            return null;
        } catch (SQLException e) {
//            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static Player insertMove(Player databasePlayer, GameSession gameSession, double duration) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        Player insertedPlayer = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();
            String sql = "insert into moves (player_id, game_id, move_duration) " +
                    "values (?, ?, ?) returning *; ";
            preparedStatement = connection.prepareStatement(sql);

            // Set parameters for query
            preparedStatement.setInt(1, databasePlayer.getId());
            preparedStatement.setInt(2, gameSession.getId());
            preparedStatement.setDouble(3, duration);

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                insertedPlayer = new Player(
                        databasePlayer.getName()
                );
                insertedPlayer.setId(databasePlayer.getId());
                insertedPlayer.setWins(databasePlayer.getWins());
                insertedPlayer.setLosses(databasePlayer.getLosses());

                return insertedPlayer;
            }
            return null;
        } catch (SQLException e) {
//            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static Player retrievePlayer(String name) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        Player retrievedPlayer = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();

            String queryPlayer = "SELECT * FROM player WHERE player_name = ?";
            preparedStatement = connection.prepareStatement(queryPlayer);
            preparedStatement.setString(1, name);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                // Fetch the updated player's information
                retrievedPlayer = new Player(name);
                retrievedPlayer.setId(resultSet.getInt("id"));
                retrievedPlayer.setWins(resultSet.getInt("number_of_wins"));
                retrievedPlayer.setLosses(resultSet.getInt("number_of_losses"));

                return retrievedPlayer;
            }
            return null;
        } catch (SQLException e) {
            //            e.printStackTrace();
            return null;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static int retrieveLastGameId() {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();

            String queryPlayer = "SELECT game_id FROM moves ORDER BY game_id DESC FETCH FIRST ROW ONLY ";
            preparedStatement = connection.prepareStatement(queryPlayer);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("game_id");
            }
            return 0;
        } catch (SQLException e) {
            //            e.printStackTrace();
            return 0;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static int retrieveLastPlayerId() {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();

            String queryPlayer = "SELECT player_id FROM moves ORDER BY player_id DESC FETCH FIRST ROW ONLY ";
            preparedStatement = connection.prepareStatement(queryPlayer);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("player_id");
            }
            return 0;
        } catch (SQLException e) {
            //            e.printStackTrace();
            return 0;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }

    public static double retrieveAverageDuration(GameSession gameSession, Player player) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();

            String queryPlayer = "SELECT avg(move_duration) as avg_duration FROM moves WHERE player_id = ? AND game_id = ?  ";
            preparedStatement = connection.prepareStatement(queryPlayer);
            preparedStatement.setInt(1, player.getId());
            preparedStatement.setInt(2, gameSession.getId());
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getDouble("avg_duration");
            }
            return 0;
        } catch (SQLException e) {
            //            e.printStackTrace();
            return 0;
        } finally {
            closeConnection(connection);
            closePrepareStatement(preparedStatement);
            closeResultSet(resultSet);
        }
    }


    private static void closeConnection(Connection conn) {
        try {
            if (conn != null)
                conn.close();
        } catch (Exception ex) {

        }
    }

    private static void closePrepareStatement(PreparedStatement preparedStatement) {
        try {
            if (preparedStatement != null)
                preparedStatement.close();
        } catch (Exception ex) {

        }
    }

    private static void closeResultSet(ResultSet resultSet) {
        try {
            if (resultSet != null)
                resultSet.close();
        } catch (Exception ex) {

        }
    }

    /**
     * Fetches data from the database and creates a series for a scatter chart.
     * The series contains the total number of moves and the average move duration for each player.
     *
     * @return XYChart.Series<Number, Number> containing the data for the scatter chart.
     */
    public static XYChart.Series<Number, Number> fetchDataForOutliers() {
        String sql = """
                SELECT p.player_name,
                       COUNT(m.move_id) AS total_moves,
                       AVG(m.move_duration) AS avg_move_duration
                FROM player p
                JOIN moves m ON m.player_id = p.id
                GROUP BY p.player_name;
                """;

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int totalMoves = rs.getInt("total_moves");
                double avgMoveDuration = rs.getDouble("avg_move_duration");
                series.getData().add(new XYChart.Data<>(totalMoves, avgMoveDuration));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return series;


    }
    /**
     * Calculates the outliers in a given series of XYChart data.
     *
     * @param series The series of XYChart data to calculate outliers from.
     * @return A list of XYChart data representing the outliers.
     */
    public static List<XYChart.Data<Number, Number>> calculateOutliers(XYChart.Series<Number, Number> series) {
        List<Double> yValues = new ArrayList<>();
        for (XYChart.Data<Number, Number> data : series.getData()) {
            yValues.add(data.getYValue().doubleValue());
        }

        Collections.sort(yValues);
        double q1 = yValues.get(yValues.size() / 4);
        double q3 = yValues.get((int) (yValues.size() * 0.75));
        double iqr = q3-q1;
        double lowerBound = q1 - 1.5 * iqr;
        double upperBound = q3 + 1.5 * iqr;
        List<XYChart.Data<Number, Number>> outliers = new ArrayList<>();
        for (XYChart.Data<Number, Number> data : series.getData()) {
            double y = data.getYValue().doubleValue();
            if (y < lowerBound || y > upperBound) {
                outliers.add(data);
            }
            else{
            }
        }
        return outliers;
    }
}