package be.kdg;

import java.sql.Connection;
import java.sql.SQLException;

import be.kdg.View.PlayerHistoryScreen.PlayerHistoryPresenter;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryView;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import be.kdg.Model.GameSession;
import be.kdg.View.Constants;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.InstructionsScreen.InstructionsPresenter;
import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.View.WinnerScreen.WinnerScreenPresenter;
import be.kdg.View.WinnerScreen.WinnerScreenView;
import be.kdg.database.DBConnection;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {
    public static  int screenWidth;
    public static  int screenHeight;
    public static void main(String[] args){
        Application.launch(args);

    }

    @Override
    public void start(Stage primaryStage) throws SQLException {
        Rectangle2D visualBounds = Screen.getPrimary().getVisualBounds();
        screenWidth = (int) visualBounds.getWidth();
        screenHeight = (int) visualBounds.getHeight();
        // Create an instance of the DBConnection class
        DBConnection dbConnection = new DBConnection();
        // Obtain a connection from the DBConnection instance
        Connection connection = dbConnection.getConnection();



//        StartScreenView startScreenView = new StartScreenView();
//        Scene scene = new Scene (startScreenView);
//        primaryStage.setScene(scene);
//        StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);

        ///////Tester///////

//        InstructionsView instructionsView = new InstructionsView();
//        Scene scene = new Scene(instructionsView);
//        primaryStage.setScene(scene);
//        InstructionsPresenter instructionsPresenter = new InstructionsPresenter(instructionsView);

///       Player History tester
        PlayerHistoryView playerHistoryView = new PlayerHistoryView();
        Scene scene = new Scene(playerHistoryView);
        PlayerHistoryPresenter playerHistoryPresenter = new PlayerHistoryPresenter(playerHistoryView);
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);

        primaryStage.setTitle("Blockade");
        primaryStage.setHeight(screenHeight);
        primaryStage.setWidth(screenWidth-180);

        primaryStage.show();
    }
}
