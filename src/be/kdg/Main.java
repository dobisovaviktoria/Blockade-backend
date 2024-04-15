package be.kdg;

import java.sql.Connection;
import java.sql.SQLException;


import be.kdg.Model.GameSession;
import be.kdg.View.Constants;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import be.kdg.View.WinnerScreen.WinnerScreenPresenter;
import be.kdg.View.WinnerScreen.WinnerScreenView;
import be.kdg.database.DBConnection;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {
    public static void main(String[] args){
        Application.launch(args);

    }

    @Override
    public void start(Stage primaryStage) throws SQLException {
        // Create an instance of the DBConnection class
        DBConnection dbConnection = new DBConnection();
        // Obtain a connection from the DBConnection instance
        Connection connection = dbConnection.getConnection();


        StartScreenView startScreenView = new StartScreenView();
        Scene scene = new Scene (startScreenView);
        primaryStage.setScene(scene);
        StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
//        WinnerScreenView winnerScreenView = new WinnerScreenView();
//        Scene scene = new Scene(winnerScreenView);
//        primaryStage.setScene(scene);
//        WinnerScreenPresenter winnerScreenPresenter= new WinnerScreenPresenter(winnerScreenView);
        primaryStage.setResizable(false);

        primaryStage.setTitle("Blockade");
        primaryStage.setHeight(Constants.HEIGHT);
        primaryStage.setWidth(Constants.WIDTH);

        primaryStage.show();
    }
}
