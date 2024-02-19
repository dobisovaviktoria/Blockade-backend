package be.kdg.integration1.team2;

import java.sql.*;


public class Database {

    public static void insertPlayerName(String playerInput) {
        try {
            Connection conn = DatabaseConn.getConnection();

            String query = "INSERT INTO int_leaderboard (player_name, move, score) VALUES ( ?, ?, ? )";
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            preparedStatement.setString(1,playerInput);
            preparedStatement.setInt(2,22);
            preparedStatement.setInt(3,33);
            preparedStatement.executeUpdate();
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static String getPlayerName(String playerInput) {
        try {
            Connection conn = DatabaseConn.getConnection();
            String query = "Select player_name from INT_leaderboard WHERE lower(player_name) = '" + playerInput.toLowerCase() + "'";
            Statement statement = conn.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            String player_name = "";
            while (resultSet.next()) {
                player_name = resultSet.getString("player_name");
            }

            return player_name;
        } catch (Exception ex) {
            System.out.println(ex);
            return "";
        }
    }

    public static void main(String[] args) {

       insertPlayerName("khaled2");
        System.out.println(getPlayerName("Khaled2"));

        Connection cx;

        {
            try {
                cx = DatabaseConn.getConnection();

                Statement statement = cx.createStatement();
                //statement.executeUpdate("DELETE * FROM INT_leaderboard");

                //statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Jack', 19, 30)");
                //statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Ben', 20, 29)");
                // statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Max', 17, 32)");
                //statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Yuri', 10, 39)");
                //statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Sass', 12, 37)");
                // statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Maxim', 16, 33)");
                // statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Tsaik', 26, 23)");
                // statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('Maxim', 10, 39)");
                // statement.executeUpdate("INSERT INTO INT_leaderboard (player_name, move, score) VALUES ('!HACKER!', 0, 999)");


                System.out.println("+----------------------------+");
                System.out.println("| Name       Score     Moves |");

                ResultSet resultSet = statement.executeQuery(
                        "SELECT * FROM INT_leaderboard ORDER BY score DESC FETCH FIRST 5 ROWS ONLY ");
                while (resultSet.next()) {
                    String player_name = resultSet.getString("player_name");
                    int score = resultSet.getInt("score");
                    int moves = resultSet.getInt("move");

                    System.out.printf("""
                            | %-10s %5d %9d |
                            """, player_name, moves, score);
                }
                System.out.println("+----------------------------+");
                resultSet.close();
                statement.close();
                // note: closing the connections will also close the resultset and statement
                cx.close();
                System.out.println("Connection closed!");

            } catch (SQLException e) {
                System.err.println("*** Database error ***");
                e.printStackTrace();
            }
        }
    }

}
