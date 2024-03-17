package be.kdg.View.InstructionsScreen;

import be.kdg.View.LoginScreen.LoginScreenPresenter;
import be.kdg.View.LoginScreen.LoginScreenView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;
import javafx.scene.control.Alert;

public class InstructionsPresenter {
    private InstructionsView instructionsView;


    public InstructionsPresenter(InstructionsView view) {
        this.instructionsView = view;
        addEventHandlers();
    }

    public void addEventHandlers(){
        instructionsView.getGoBackButton().setOnAction(e -> {
            StartScreenView startScreenView = new StartScreenView();
            instructionsView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });
    }

    InstructionsView getInstructionsView() {
        return instructionsView;
    }
}
