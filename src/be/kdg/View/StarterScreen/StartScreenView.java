package be.kdg.View.StarterScreen;

import be.kdg.Model.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Font;

public class StartScreenView extends VBox {

    private Button loginGameButton;
    private Button loadGameButton;

    private Button instructionButton;
    private Button leaderboardButton;




    public StartScreenView() {

        initialiseNodes();
        layoutNodes();
    }

    public Button getloginbutton() {
        return loginGameButton;
    }

    public Button getLoadGameButton() {
        return loadGameButton;
    }

    public Button getInstructionButton() {
        return instructionButton;
    }

    public Button getLeaderboardButton() {
        return leaderboardButton;
    }
    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;
    private void initialiseNodes() {
        this.loginGameButton = new Button("Log in ");
        this.loadGameButton = new Button("Load Previous Game");
        this.instructionButton = new Button("Instructions");
        this.leaderboardButton = new Button("Leaderboard");


        loginGameButton.setStyle(buttonStyle);
        loadGameButton.setStyle(buttonStyle);
        instructionButton.setStyle(buttonStyle);
        leaderboardButton.setStyle(buttonStyle);

        loginGameButton.setFont(new Font(14));
        loadGameButton.setFont(new Font(14));
        instructionButton.setFont(new Font(14));
        leaderboardButton.setFont(new Font(14));



        // this.backgroundFill = new BackgroundFill(Color.SKYBLUE,new CornerRadii(2),new Insets(2));

    }

    private void layoutNodes() {


        getChildren().addAll(loginGameButton, instructionButton, loadGameButton, leaderboardButton);
        setAlignment(Pos.CENTER_RIGHT);
        setSpacing(20);
        setPadding(new Insets(10));
        setBackground(new Background(new BackgroundImage(new Image("/img/background_startscreen.jpg"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Constants.WIDTH, Constants.HEIGHT, false, false,
                false, false))));

    }
}
