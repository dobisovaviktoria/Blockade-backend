package be.kdg.View.StarterScreen;

import be.kdg.View.LoginScreen.LoginScreenPresenter;
import be.kdg.View.LoginScreen.LoginScreenView;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.WindowEvent;

public class StartScreenPresenter {


    private StartScreenView view;
    private Alert alert;


    public StartScreenPresenter(StartScreenView view) {
        this.view = view;
        addEventHandlers();
    }



    private void addEventHandlers() {
        view.getloginbutton().setOnAction(e -> {
            LoginScreenView loginScreenView= new LoginScreenView();
            view.getScene().setRoot(loginScreenView);
            LoginScreenPresenter loginScreenPresenter= new LoginScreenPresenter(loginScreenView);
            loginScreenView.getScene().getWindow().sizeToScene();
        });

        view.getInstructionButton().setOnAction(e -> {
             //create an instruction view
            // create an instruction presenter

        });
        view.getLoadGameButton().setOnAction(e -> {
            //create view and presenter
        });
        view.getLeaderboardButton().setOnAction(e -> {
            //create view and presenter
        });
        ////////////////////**********CLOSE THE WINDOW**********/////////////////////////
        view.getScene().getWindow().setOnCloseRequest(wEvent -> closeApplication(wEvent));

    }

             private void closeApplication(WindowEvent event ) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("Opps! ");
            alert.setContentText("DO YOU REALLY WANT TO LEAVE ME?");
            alert.getButtonTypes().clear();
            ButtonType no = new ButtonType("NOOOO!!!");
            ButtonType yes = new ButtonType("YESSSSSS!!!!");
            alert.getButtonTypes().addAll(no, yes);
            alert.showAndWait();
            if (alert.getResult() == null || alert.getResult().equals(no)) {
                event.consume();


    }
}}