package be.kdg.View.WinnerScreen;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;

public class WinnerScreenView extends BorderPane {

    private Button exitButton;
    private Button playAgainButton;
    private  Button leaderboardButtton;
    private Text congratsMsg;
    private Text winnerName;


    public Button getExitButton() {
        return exitButton;
    }

    public Button getPlayAgainButton() {
        return playAgainButton;
    }

    public Button getLeaderboardButtton() {
        return leaderboardButtton;
    }

    public Text getWinnerName() {
        return winnerName;
    }


    public WinnerScreenView(){
        initialiseNodes();
        layoutNodes();
    }


    private void initialiseNodes() {
        exitButton = new Button("Exit");
        playAgainButton = new Button("Play again");
        leaderboardButtton = new Button("LeaderBoard");
        congratsMsg = new Text("Congratulations!!!");
        winnerName = new Text("WinnerName");
        //need to get the name from the game;


    }

    private void layoutNodes() {
      setTop(congratsMsg);
      setAlignment(congratsMsg, Pos.TOP_CENTER);
      setCenter(winnerName);

        HBox hBox = new HBox();
        hBox.getChildren().add(2, leaderboardButtton);
        hBox.getChildren().add(3, playAgainButton);
        hBox.getChildren().add(4, exitButton);
        setBottom(hBox);
        setAlignment(hBox, Pos.BOTTOM_CENTER);


    }

}
