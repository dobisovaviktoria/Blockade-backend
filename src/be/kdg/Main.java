package be.kdg;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import be.kdg.Model.*;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.LeaderboardView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.database.DBConnection;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {
    public static void main(String[] args){
        //Scanner scanner = new Scanner(System.in);

        Application.launch(args);

//        Player freddy = new Player("Freddy", Color.RED);
//        AIOpponent cpu1 = new AIOpponent(Color.GREEN);
//        Player wael = new Player("Wael", Color.YELLOW);
//        AIOpponent cpu2 = new AIOpponent(Color.BLUE);
//
//        // Create a list and add the participants
//        ArrayList<Participant> participants = new ArrayList<>();
//        participants.add(freddy);
//
//        // Create the be.kdg.Model.GameSession with the list of participants
//        GameSession session = new GameSession(participants);
//        Board board = new Board();
//        System.out.println(board);
//        session.getPlayers().forEach(System.out::println);
//        session.startGameLoop();
    }

    @Override
    public void start(Stage primaryStage) throws SQLException {
        // Create an instance of the DBConnection class
        DBConnection dbConnection = new DBConnection();
        // Obtain a connection from the DBConnection instance
        Connection connection = dbConnection.getConnection();

        // Create the leaderboard view and presenter
        LeaderboardView leaderboardView = new LeaderboardView();
        LeaderboardPresenter leaderboardPresenter = new LeaderboardPresenter();

        /*
        Scene scene = new Scene(leaderboardView);
        primaryStage.setScene(scene);
        */

        StartScreenView startScreenView = new StartScreenView();
        Scene scene = new Scene (startScreenView);
        primaryStage.setScene(scene);
        StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);

        primaryStage.setResizable(false);

        primaryStage.setTitle("Game Board");
        primaryStage.setHeight(Constants.HEIGHT);
        primaryStage.setWidth(Constants.WIDTH);

        primaryStage.show();
    }
}
