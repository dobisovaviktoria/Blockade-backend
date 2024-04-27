package be.kdg.View.LoginScreen;

import be.kdg.Main;
import be.kdg.View.Constants;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

public class LoginScreenView extends GridPane {
    private Button goBackButton;
    private TextField name1;
    private Button toggleAI1;
    private TextField name2;
    private Button toggleAI2;
    private TextField name3;
    private Button toggleAI3;
    private TextField name4;
    private Button toggleAI4;
    private Button startButton;


    public Button getGoBackButton() {
        return goBackButton;
    }
    public TextField getName1() {return name1;}
    public Button getToggleAI1() {
        return toggleAI1;
    }
    public TextField getName2() {
        return name2;
    }
    public Button getToggleAI2() {
        return toggleAI2;
    } public TextField getName3() {
        return name3;
    }
    public Button getToggleAI3() {return toggleAI3;}
    public TextField getName4() {return name4;}
    public Button getToggleAI4() {return toggleAI4;}
    public Button getStartButton() {return startButton;}
    public LoginScreenView() {
        initialiseNodes();
        layoutNodes();}
    private void initialiseNodes() {
        goBackButton = new Button("Go Back");
        //PLAYER1
        name1 = new TextField("Name");
        toggleAI1 = new Button("Toggle AI");
        //PLAYER2
        name2 = new TextField("Name");
        toggleAI2 = new Button("Toggle AI");
        //PLAYER3
        name3 = new TextField("Name");
        toggleAI3 = new Button("Toggle AI");
        //PLAYER4
        name4 = new TextField("Name");
        toggleAI4 = new Button("Toggle AI");
        //Start button
        startButton = new Button("Start");}
    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-padding: 8px 10px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;
    private void layoutNodes() {
        add(goBackButton,0,0);
        setColumnSpan(goBackButton, 3);
        goBackButton.setStyle(buttonStyle);

        // Player 1
        ImageView player1Profile = new ImageView(new Image("/img/player1.jpg"));
        player1Profile.setFitWidth(Constants.PLAYER_PROFILE_WIDTH);
        player1Profile.setFitHeight(Constants.PLAYER_PROFILE_HEIGHT);
        VBox vBox1 = new VBox(player1Profile, name1, toggleAI1);
        vBox1.setSpacing(Constants.V_BOX_SPACING_PROFILES);

        // Player 2
        ImageView player2Profile = new ImageView(new Image("/img/player2.jpg"));
        player2Profile.setFitWidth(Constants.PLAYER_PROFILE_WIDTH);
        player2Profile.setFitHeight(Constants.PLAYER_PROFILE_HEIGHT);
        VBox vBox2 = new VBox(player2Profile, name2, toggleAI2);
        vBox2.setSpacing(Constants.V_BOX_SPACING_PROFILES);

        // Player 3
        ImageView player3Profile = new ImageView(new Image("/img/player3.jpg"));
        player3Profile.setFitWidth(Constants.PLAYER_PROFILE_WIDTH);
        player3Profile.setFitHeight(Constants.PLAYER_PROFILE_HEIGHT);
        VBox vBox3 = new VBox(player3Profile, name3, toggleAI3);
        vBox3.setSpacing(Constants.V_BOX_SPACING_PROFILES);

        // Player 4
        ImageView player4Profile = new ImageView(new Image("/img/player4.jpg"));
        player4Profile.setFitWidth(Constants.PLAYER_PROFILE_WIDTH);
        player4Profile.setFitHeight(Constants.PLAYER_PROFILE_HEIGHT);
        VBox vBox4 = new VBox(player4Profile, name4, toggleAI4);
        vBox4.setSpacing(Constants.V_BOX_SPACING_PROFILES);

        // Add player VBox containers to the GridPane
        add(vBox1, 1, 2);
        add(vBox2,5,2);
        add(vBox3, 1, 6);
        add(vBox4, 5, 6);
        add(startButton, 7, 0);
        startButton.setStyle(buttonStyle);
        setColumnSpan(startButton, 2);

        // setAlignment(Pos.CENTER);
        setHgap(Constants.H_GAP_LOGIN_SCREEN);
        setVgap(Constants.V_GAP_LOGIN_SCREEN);

        //setting the background
        setBackground(new Background(new BackgroundImage(new Image("/img/BG.png"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth,Main.screenHeight, false, false,
                false, false))));


        Glow glow = new Glow();
        glow.setLevel(1.4); // Adjust glow intensity as needed
        goBackButton.setEffect(glow);
        startButton.setEffect(glow);
        Label bottomText = new Label("Darling, you HAVE TO press enter after filling out your name! ");
        setMargin(bottomText, new Insets(20));
        setColumnSpan(bottomText, 8);
        bottomText.setStyle("-fx-font-size: 15px; -fx-font-family: 'Georgia Pro Cond Semibold'; -fx-fill: #170711");
        bottomText.setAlignment(Pos.CENTER);
        add(bottomText ,0,7 );
    }

}
