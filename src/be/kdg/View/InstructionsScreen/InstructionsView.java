package be.kdg.View.InstructionsScreen;

import be.kdg.Main;
import be.kdg.View.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class InstructionsView extends BorderPane {
        Button goBackButton;
        VBox textBox;
        Text objectiveTitle;
        Text objectiveText;
        Text gameInstructionsTitle;
        Text gameInstructionsText;
        Text gameEndTitle;
        Text gameEndText;
        Font font = Font.font("Lucida Bright", FontWeight.BOLD, 20);
        Font font2 = Font.font("Lucida Bright", 14);

        private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 20px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;

        public InstructionsView(){
            initialiseNodes();
            layoutNodes();
        }

        public void initialiseNodes(){
            goBackButton = new Button("Go back");
            goBackButton.setStyle(buttonStyle);

            objectiveTitle = new Text("OBJECTIVE");
            objectiveTitle.setFont(font);
            objectiveText = new Text(Constants.objective);
            objectiveText.setFont(font2);

            gameInstructionsTitle = new Text("HOW TO PLAY?");
            gameInstructionsTitle.setFont(font);
            gameInstructionsText = new Text(Constants.gameInstructions);
            gameInstructionsText.setFont(font2);

            gameEndTitle = new Text("END OF THE GAME");
            gameEndTitle.setFont(font);
            gameEndText = new Text(Constants.gameEnd);
            gameEndText.setFont(font2);

            textBox = new VBox(10);
            textBox.getChildren().addAll(objectiveTitle);
            textBox.getChildren().addAll(objectiveText);
            textBox.getChildren().addAll(gameInstructionsTitle);
            textBox.getChildren().addAll(gameInstructionsText);
            textBox.getChildren().addAll(gameEndTitle);
            textBox.getChildren().addAll(gameEndText);

            setBackground(new Background(new BackgroundImage(
                    new Image("/img/BG.png"),
                    BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth,Main.screenHeight, false, false,
                    false, false))));
        }

        public void layoutNodes(){
            setTop(goBackButton);
            textBox.setAlignment(Pos.CENTER);
            setCenter(textBox);

            setMargin(goBackButton, new Insets(10, 0, 10, 10));
        }

    Button getGoBackButton() {
        return goBackButton;
    }
}
