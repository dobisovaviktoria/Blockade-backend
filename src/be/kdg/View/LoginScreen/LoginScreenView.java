package be.kdg.View.LoginScreen;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

public class LoginScreenView extends GridPane {
   // Image player1Image = new Image("S1Backgound.jpg");
    private Button goBackButton;
    private Text player1;
    private TextField name1;
    private Button AI1;
    private Text player2;
    private  TextField name2;
    private Button AI2;
    private Text player3;
    private  TextField name3;
    private Button AI3;
    private Text player4;
    private  TextField name4;
    private Button AI4;
    private Button startButton;


    public Button getGoBackButton() {
        return goBackButton;
    }

    public Text getPlayer1() {
        return player1;
    }

    public TextField getName1() {
        return name1;
    }

    public Button getAI1() {
        return AI1;
    }

    public Text getPlayer2() {
        return player2;
    }

    public TextField getName2() {
        return name2;
    }

    public Button getAI2() {
        return AI2;
    }

    public Text getPlayer3() {
        return player3;
    }

    public TextField getName3() {
        return name3;
    }

    public Button getAI3() {
        return AI3;
    }

    public Text getPlayer4() {
        return player4;
    }

    public TextField getName4() {
        return name4;
    }

    public Button getAI4() {
        return AI4;
    }

    public Button getStartButton() {
        return startButton;
    }

    public LoginScreenView() {

        initialiseNodes();
        layoutNodes();

    }


    private void initialiseNodes() {

       goBackButton = new Button("Go Back");
       //PLAYER1
       name1 = new TextField("Name");
       AI1 = new Button("Toggle AI");
       player1 = new Text("PLAYER 1");
       //PLAYER2
        name2 = new TextField("Name");
        AI2 = new Button("Toggle AI");
        //PLAYER3
        name3 = new TextField("Name");
        AI3 = new Button("Toggle AI");
        //PLAYER4
        name4 = new TextField("Name");
        AI4 = new Button("Toggle AI");
        //Start button
        startButton = new Button("Start");


    }
    private void layoutNodes() {
        add(goBackButton, 0, 0);
        //////PLAYER1
    //    add(new ImageView(player1Image), 0,1);
        
        add(name1, 0, 3 );
        add(AI1, 0, 4);
        //////PLAYER2
        add(name2, 6, 3);
        add(AI2, 6, 4);
        //////PLAYER3
        add(name3, 0, 7);
        add(AI3, 0, 8);
        //////PLAYER4
        add(name4, 6, 7);
        add(AI4, 6, 8);
        //start
        add(startButton, 7, 9);
        setVisible(true);
        setVgap(30);
        setHgap(10);



    }
}
