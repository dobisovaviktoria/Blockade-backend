package be.kdg.View.GraphScreen;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainGraph extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        GraphScreenView graphScreenView= new GraphScreenView();
        GraphScreenPresenter graphScreenPresenter= new GraphScreenPresenter(graphScreenView);
        stage.setScene(new Scene(graphScreenView));
        stage.setTitle("Graph for players");
        stage.setHeight(600);
        stage.setWidth(600);
        stage.show();
    }
}
