package be.kdg.integration1.team2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;



public class Database extends Score {

    public static void main(String[] args) {
        Connection cx;

        {
            try {
                cx = DriverManager.getConnection("jdbc:postgresql://localhost:5432/integration",
                        "postgres","Student_1234" );
                Statement statement = cx.createStatement();
                statement.executeUpdate(
                        "CREATE TABLE IF NOT EXISTS Leaderboard (player_name VARCHAR(15) not null, moves NUMERIC(2) not null, score NUMERIC(3) not null)");
                statement.executeUpdate("DELETE FROM Leaderboard");

                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Jack', 19, 30)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Ben', 20, 29)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Max', 17, 32)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Yuri', 10, 39)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Sass', 12, 37)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Maxim', 16, 33)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Tsaik', 26, 23)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('Maxim', 10, 39)");
                statement.executeUpdate("INSERT INTO Leaderboard (player_name, moves, score) VALUES ('!HACKER!', 0, 999)");



                System.out.println("+----------------------------+");
                System.out.println("| Name       Score     Moves |");

                ResultSet resultSet = statement.executeQuery(
                    "SELECT * FROM Leaderboard where lower(player_name)='maxim' ORDER BY score DESC FETCH FIRST 5 ROWS ONLY ");
                while (resultSet.next()){
                    String player_name = resultSet.getString(1);
                    int score = resultSet.getInt(2);
                    int moves = resultSet.getInt(3);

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
