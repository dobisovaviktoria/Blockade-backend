package be.kdg.View.GameScreen;

import be.kdg.View.InstructionsScreen.InstructionsView;
import be.kdg.View.StarterScreen.StartScreenPresenter;
import be.kdg.View.StarterScreen.StartScreenView;

public class GamePresenter {
    private BoardView boardView;


    public GamePresenter(BoardView view) {
        this.boardView = view;
        addEventHandlers();
    }

    public void addEventHandlers(){
        boardView.getGoBackButton().setOnAction(e -> {
            StartScreenView startScreenView = new StartScreenView();
            boardView.getScene().setRoot(startScreenView);
            StartScreenPresenter startScreenPresenter = new StartScreenPresenter(startScreenView);
            startScreenView.getScene().getWindow();
        });
    }

    BoardView getBoardView() {
        return boardView;
    }
}
