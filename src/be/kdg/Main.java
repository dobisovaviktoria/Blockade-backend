package be.kdg;

import java.sql.Connection;
import java.sql.SQLException;

import be.kdg.View.OutliersScreen.OutliersGraphPresenter;
import be.kdg.View.OutliersScreen.OutliersGraphView;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryPresenter;
import be.kdg.View.PlayerHistoryScreen.PlayerHistoryView;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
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


        StartScreenView startScreenView = new StartScreenView();
        Scene scene = new Scene (startScreenView);
        primaryStage.setScene(scene);
        StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);



/////       Player History tester
//        PlayerHistoryView playerHistoryView = new PlayerHistoryView();
//        Scene scene = new Scene(playerHistoryView);
//        PlayerHistoryPresenter playerHistoryPresenter = new PlayerHistoryPresenter(playerHistoryView);
//        primaryStage.setScene(scene);
//        primaryStage.setResizable(true);
//

//        ////Outliers graph

//        OutliersGraphView outliersGraphView = new OutliersGraphView();
//        OutliersGraphPresenter outliersGraphPresenter  = new OutliersGraphPresenter(outliersGraphView);
//        Scene scene = new Scene(outliersGraphView);
//        primaryStage.setScene(scene);


        primaryStage.setTitle("Blockade");
        primaryStage.setHeight(screenHeight);
        primaryStage.setWidth(screenWidth-180);

        primaryStage.show();
    }
}
