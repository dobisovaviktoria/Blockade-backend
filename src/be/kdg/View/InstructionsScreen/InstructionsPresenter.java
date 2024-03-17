package be.kdg.View.InstructionsScreen;

import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;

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
