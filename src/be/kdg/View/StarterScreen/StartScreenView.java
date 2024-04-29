package be.kdg.View.StarterScreen;

import be.kdg.Main;
import be.kdg.View.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.layout.*;

public class StartScreenView extends BorderPane {
    private Button loginGameButton;

    private Button instructionButton;
    private Button leaderboardButton;

    public StartScreenView() {
        initialiseNodes();
        layoutNodes();
    }
    Button getloginbutton() {
        return loginGameButton;
    }

    Button getInstructionButton() {
        return instructionButton;
    }
    Button getLeaderboardButton() {
        return leaderboardButton;
    }
    private static final String buttonStyle = """
                -fx-background-colors: #170711;
                -fx-text-fill: white;
                -fx-font-size: 20px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;
    private void initialiseNodes() {
        loginGameButton = new Button("Log in ");
        instructionButton = new Button("Instructions");
        leaderboardButton = new Button("Leaderboard");
    }

    private void layoutNodes() {
        VBox vBox = new VBox();
        loginGameButton.setStyle(buttonStyle);
        instructionButton.setStyle(buttonStyle);
        leaderboardButton.setStyle(buttonStyle);
        vBox.setSpacing(Constants.V_BOX_SPACING_START_SCREEN);
        setPadding(new Insets(Constants.V_BOX_PADDING_START_SCREEN));
        vBox.setAlignment(Pos.CENTER); // Aligning the VBox content to the center
        vBox.getChildren().addAll(loginGameButton, instructionButton, leaderboardButton);
        setCenter(vBox);
        setAlignment(vBox, Pos.CENTER);
      /////setting the background
        setBackground(new Background(new BackgroundImage(new Image("/img/BG.png"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth,Main.screenHeight, false, false,
                false, false))));
        Glow glow = new Glow();
        glow.setLevel(1.4); // Adjust glow intensity as needed

        loginGameButton.setEffect(glow);
        instructionButton.setEffect(glow);
        leaderboardButton.setEffect(glow);

    }
}
