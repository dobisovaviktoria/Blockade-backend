package be.kdg;

import java.util.ArrayList;

import be.kdg.Model.*;
import be.kdg.View.BoardView;
import be.kdg.View.InstructionsView;
import be.kdg.View.LeaderboardView.LeaderboardPresenter;
import be.kdg.View.LeaderboardView.LeaderboardView;
import be.kdg.View.LoginScreen.LoginScreenPresenter;
import be.kdg.View.LoginScreen.LoginScreenView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args){
        //Scanner scanner = new Scanner(System.in);

        Application.launch(args);

        Player freddy = new Player("Freddy", Color.RED);
        AIOpponent cpu1 = new AIOpponent(Color.GREEN);
        Player wael = new Player("Wael", Color.YELLOW);
        AIOpponent cpu2 = new AIOpponent(Color.BLUE);

        // Create a list and add the participants
        ArrayList<Participant> participants = new ArrayList<>();
        participants.add(freddy);

        // Create the be.kdg.Model.GameSession with the list of participants
        GameSession session = new GameSession(participants);
        Board board = new Board();
        System.out.println(board);
        session.getPlayers().forEach(System.out::println);
        session.startGameLoop();
    }

    @Override
    public void start(Stage primaryStage) {
        LeaderboardPresenter presenter = new LeaderboardPresenter();
        LeaderboardView view = new LeaderboardView(primaryStage, presenter);
        StartScreenView startScreenView = new StartScreenView();

        //InstructionsView instructionsView = new InstructionsView();
 //       Scene scene = new Scene (startScreenView);
//        StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
//
//        primaryStage.setScene(scene);
        primaryStage.setResizable(false);

//        primaryStage.setTitle("Game Board");
        primaryStage.setTitle("Leaderboard");
        primaryStage.setHeight(Constants.HEIGHT);
        primaryStage.setWidth(Constants.WIDTH);

        primaryStage.show();
    }
}
