package be.kdg.database;

import be.kdg.Model.GameSession;
import be.kdg.Model.Player;
import javafx.scene.text.Text;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
                String updateQuery = "UPDATE player SET rank = ?, number_of_games_played = ?, " +
                        "number_of_wins = ?, number_of_losses = ?, " +
                        "percentage_of_games_won = ?, avg_nr_of_moves = ?, " +
                        "avg_duration_per_move = ? WHERE player_name = ?";
                preparedStatement = connection.prepareStatement(updateQuery);
                int gamesNumber = (databasePlayer.getWins() + databasePlayer.getLosses()) == 0 ? 0 :
                        (databasePlayer.getWins() * 100) / (databasePlayer.getWins() + databasePlayer.getLosses());
                float avgNumberOfMoves = Objects.requireNonNull(retrievePlayer(databasePlayer.getName())).getNumberOfMoves();
                preparedStatement.setInt(1, 9);
                preparedStatement.setInt(2, databasePlayer.getWins() + databasePlayer.getLosses());
                preparedStatement.setInt(3, databasePlayer.getWins());
                preparedStatement.setInt(4, databasePlayer.getLosses());
                preparedStatement.setInt(5, gamesNumber);
                preparedStatement.setFloat(6, (avgNumberOfMoves * (databasePlayer.getWins() + databasePlayer.getLosses() - 1) + databasePlayer.getNumberOfMoves()) / (databasePlayer.getWins() + databasePlayer.getLosses()));
                preparedStatement.setFloat(7, 10);
                preparedStatement.setString(8, databasePlayer.getName());
                preparedStatement.executeUpdate();

                // Fetch the updated player's information
                insertedPlayer = new Player(databasePlayer.getName());
                insertedPlayer.setId(resultSet.getInt("id"));
                insertedPlayer.setWins(databasePlayer.getWins());
                insertedPlayer.setLosses(databasePlayer.getLosses());
            } else {

                String sql = "insert into player (player_name, rank, number_of_games_played, number_of_wins, number_of_losses, percentage_of_games_won, avg_nr_of_moves, avg_duration_per_move) " +
                        "values (?, ?, ?, ?, ?, ?, ?, ?) returning *; ";
                preparedStatement = connection.prepareStatement(sql);

                int gamesNumber;
                if (databasePlayer.getWins() == 0 & databasePlayer.getLosses() == 0) {
                    gamesNumber = 0;
                } else {
                    gamesNumber = databasePlayer.getWins() / (databasePlayer.getWins() + databasePlayer.getLosses()) * 100;
                }

                // Set parameters for query
                preparedStatement.setString(1, databasePlayer.getName());
                preparedStatement.setInt(2, 9);
                preparedStatement.setInt(3, databasePlayer.getWins() + databasePlayer.getLosses());
                preparedStatement.setInt(4, databasePlayer.getWins());
                preparedStatement.setInt(5, databasePlayer.getLosses());
                preparedStatement.setInt(6, gamesNumber);
                preparedStatement.setFloat(7, databasePlayer.getNumberOfMoves());
                preparedStatement.setFloat(8, 10);

                //Execute the query
                resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    insertedPlayer = new Player(databasePlayer.getName());
                    databasePlayer.setId(resultSet.getInt("id"));
                    insertedPlayer.setId(resultSet.getInt("id"));
                    insertedPlayer.setWins(resultSet.getInt("number_of_wins"));
                    databasePlayer.setWins(resultSet.getInt("number_of_wins"));
                    insertedPlayer.setLosses(resultSet.getInt("number_of_losses"));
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
            String sql = "insert into game (winner, duration, date_and_time) " +
                    "values (?, ?, ?) returning *; ";
            preparedStatement = connection.prepareStatement(sql);

            java.util.Date today = new java.util.Date();
            // Set parameters for query
            preparedStatement.setString(1, databasePlayer.getName());
            preparedStatement.setInt(2, gameSession.getDuration());
            preparedStatement.setTimestamp(3, new Timestamp(today.getTime()));

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                insertGamesession = new GameSession(gameSession.getId(), gameSession.getDuration(), gameSession.getWinner());
                insertGamesession.setId(resultSet.getInt("game_id"));
                gameSession.setId(resultSet.getInt("game_id"));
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

    public static Player insertStatistics(Player databasePlayer, GameSession gameSession) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        Player insertedPlayer = null;
        try {
            // Create connection and execute query
            connection = DBConnection.getConnection();
            String sql = "insert into player_statistics_per_game (player_id, game_id, avg_duration_per_move, number_of_moves, game_result) " +
                    "values (?, ?, ?, ?, ?) returning *; ";
            preparedStatement = connection.prepareStatement(sql);

            // Set parameters for query
            preparedStatement.setInt(1, databasePlayer.getId());
            preparedStatement.setInt(2, gameSession.getId());
            preparedStatement.setFloat(3, 10);
            preparedStatement.setFloat(4, databasePlayer.getNumberOfMoves());
            if (databasePlayer.getColor().toString().equals(gameSession.getWinner())) {
                preparedStatement.setString(5, "w");
            } else {
                preparedStatement.setString(5, "l");
            }

            //Execute the query
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                insertedPlayer = new Player(
                        databasePlayer.getName()
                );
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
                retrievedPlayer.setNumberOfMoves(resultSet.getFloat("avg_nr_of_moves"));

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
}