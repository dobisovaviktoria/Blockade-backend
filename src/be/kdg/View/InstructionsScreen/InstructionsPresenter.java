package be.kdg.View.InstructionsScreen;

import be.kdg.Model.Dice;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;

public class InstructionsPresenter {
    private InstructionsView instructionsView;
    private String previousScreen = "";


    public InstructionsPresenter(InstructionsView view) {
        this.instructionsView = view;
        addEventHandlers();
    }

    public void addEventHandlers(){
        instructionsView.getGoBackButton().setOnAction(e -> {
            if (getPreviousScreen().equals("StarterScreen")){
                StartScreenView startScreenView = new StartScreenView();
                instructionsView.getScene().setRoot(startScreenView);
                StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
                startScreenView.getScene().getWindow();
            } else {
                BoardView boardView = new BoardView();
                instructionsView.getScene().setRoot(boardView);
                Dice dice = new Dice();
                GamePresenter gamePresenter = new GamePresenter(boardView, dice);
                boardView.getScene().getWindow();
            }

        });
    }

    InstructionsView getInstructionsView() {
        return instructionsView;
    }

    public String getPreviousScreen() {
        return previousScreen;
    }

    public void setPreviousScreen(String previousScreen) {
        this.previousScreen = previousScreen;
    }
}
