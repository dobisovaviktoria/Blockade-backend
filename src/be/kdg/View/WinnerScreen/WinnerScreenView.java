package be.kdg.View.WinnerScreen;

import be.kdg.Main;
import be.kdg.View.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class WinnerScreenView extends BorderPane {

    private Button exitButton;
    private Button playAgainButton;
    private  Button leaderboardButtton;
    private Text duration;
    private Text winnerText;
    private Text durationText;
    private Text winnerName;


    public Button getExitButton() {return exitButton;}
    public Button getPlayAgainButton() {return playAgainButton;}
    public Button getLeaderboardButtton() {return leaderboardButtton;}
    public Text getWinnerName() {return winnerName;}
    public Text getDuration(){return duration;}
    private static final String buttonStyle = """
                -fx-background-colors: #170711;
                -fx-text-fill: white;
                -fx-font-size: 18px;
                -fx-padding: 10px 12px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;

    public WinnerScreenView(){
        initialiseNodes();
        layoutNodes();
    }


    private void initialiseNodes() {
        exitButton = new Button("Exit");
        playAgainButton = new Button("Play again");
        leaderboardButtton = new Button("LeaderBoard");
        winnerName = new Text("WinnerName");
        duration = new Text("Duration");
        winnerText = new Text("Winner: ");
        durationText = new Text("Playtime: ");

        //need to get the name from the game;
        }

    private void layoutNodes() {
        HBox gameDuration = new HBox(1);
        winnerText.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));
        durationText.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));
        winnerName.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));;
        setMargin(winnerName, new Insets(Main.screenWidth*0.035));
        duration.setFont(Font.font("Comic Sans MS", FontWeight.BOLD, Main.screenWidth*0.025));
        setMargin(duration, new Insets(Main.screenWidth*0.035));
        gameDuration.getChildren().addAll(winnerText, winnerName);
        Text spacing = new Text(" ".repeat((int) (Main.screenWidth*0.05)));
        gameDuration.getChildren().add(spacing);
        gameDuration.getChildren().addAll(durationText, duration);
        setTop(gameDuration);
        setMargin(gameDuration, new Insets(Main.screenWidth*0.05));

        HBox hBox = new HBox();
        hBox.getChildren().addAll(leaderboardButtton,playAgainButton,exitButton);
        setBottom(hBox);
        setAlignment(hBox, Pos.BOTTOM_CENTER);
        leaderboardButtton.setStyle(buttonStyle);
        playAgainButton.setStyle(buttonStyle);
        exitButton.setStyle(buttonStyle);
        hBox.setSpacing(Main.screenWidth*0.25);
        setMargin(hBox,new Insets(Main.screenWidth*0.035));

        //Glow
        Glow glow = new Glow();
        glow.setLevel(1.4); // Adjust glow intensity as needed
        leaderboardButtton.setEffect(glow);
        playAgainButton.setEffect(glow);
        exitButton.setEffect(glow);
        winnerName.setEffect(glow);


        ///Background

        setBackground(new Background(new BackgroundImage(new Image("/img/WinnerBG.png"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth, Main.screenHeight, false, false,
                false, false))));
    }

}
