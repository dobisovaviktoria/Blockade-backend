package be.kdg.View.LoginScreen;


import be.kdg.Model.Constants;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public class LoginScreenPresenter {
    LoginScreenView loginScreenView = new LoginScreenView();

    public LoginScreenPresenter( LoginScreenView loginScreenView) {
        loginScreenView.getGoBackButton().setOnAction(actionEvent -> {
            StartScreenView startScreenView= new StartScreenView();
            // Create a new scene with mainScreenView
            Scene scene = new Scene(startScreenView);
            // Get the window (stage) from the scene
            Stage stage = (Stage) loginScreenView.getScene().getWindow();
            // Set the scene on the stage
            stage.setScene(scene);
            stage.setWidth(Constants.WIDTH);
            stage.setHeight(Constants.HEIGHT);
            stage.setResizable(false);
            // Show the stage
            stage.show();
            StartScreenPresenter startScreenPresenter= new StartScreenPresenter(startScreenView);
        });
        //FILL OUT THE NAME 1 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName1().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player1Name = loginScreenView.getName1().getText();
                loginScreenView.getName1().clear();
            }
        });
        //FILL OUT THE NAME 2 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName2().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player2Name = loginScreenView.getName2().getText();
                loginScreenView.getName2().clear();
            }
        });
        //FILL OUT THE NAME 3 + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName3().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player4Name = loginScreenView.getName3().getText();
                loginScreenView.getName3().clear();
            }
        });
        //FILL OUT THE NAME 4  + SAVE IT + CLEARED THE BOX WHEN "ENTER" IS PRESSED
        loginScreenView.getName4().setOnKeyPressed(keyEvent -> {
            if (keyEvent.getCode() == KeyCode.ENTER){
                String player4Name = loginScreenView.getName4().getText();
                loginScreenView.getName4().clear();
            }
        });
        loginScreenView.getToggleAI1().setOnAction(actionEvent -> toggleAI());
        loginScreenView.getToggleAI2().setOnAction(actionEvent -> toggleAI());
        loginScreenView.getToggleAI3().setOnAction(actionEvent -> toggleAI());
        loginScreenView.getToggleAI4().setOnAction(actionEvent -> toggleAI());

        loginScreenView.getStartButton().setOnAction(actionEvent -> {
            // Handle start button action
        });

    }
    public void toggleAI(){
        //////AI
    }
}
