package be.kdg.View.InstructionsScreen;

import be.kdg.Model.GameSession;
import be.kdg.View.GameScreen.BoardView;
import be.kdg.View.GameScreen.GamePresenter;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;

public class InstructionsPresenter {
    private InstructionsView instructionsView;
    private  GameSession gameSession;
 private BoardView boardView;

    public InstructionsPresenter(InstructionsView instructionsView) {
        this.instructionsView = instructionsView;
        addEventHandlers();
    }

//    public InstructionsPresenter(InstructionsView view, GameSession gameSession) {
//        this.instructionsView = view;
//        this.gameSession = gameSession;
//        addEventHandlers();
//    }
    public InstructionsPresenter(InstructionsView view, GameSession gameSession,BoardView boardView) {
        this.instructionsView = view;
        this.gameSession = gameSession;
        this.boardView= boardView;
        addEventHandlers();
    }

    public void addEventHandlers(){
        instructionsView.getGoBackButton().setOnAction(e -> {
            if (!gameSession.isCurrentlyPlaying()){
            StartScreenView startScreenView = new StartScreenView();
            instructionsView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();}
            else {

                instructionsView.getScene().setRoot(boardView);

            }
        });
    }

    InstructionsView getInstructionsView() {
        return instructionsView;
    }


}