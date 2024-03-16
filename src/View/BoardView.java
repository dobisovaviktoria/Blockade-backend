package View;

import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
public class BoardView extends BorderPane {
    private Button rollButton;
    private Button rules;
    private Button saveAndQuit;

    public BoardView(){
        initialiseNodes();
        layoutNodes();
    }


    public void initialiseNodes(){
        rollButton = new Button("Roll");
        rules = new Button("Rules");
        saveAndQuit = new Button("Save and Quit");
    }

    public void layoutNodes(){
        setRight(rollButton);
        setAlignment(rollButton, Pos.TOP_RIGHT);

        setRight((rules));
        setAlignment(rules, Pos.CENTER_RIGHT);

        setRight((saveAndQuit));
        setAlignment(saveAndQuit,Pos.BOTTOM_RIGHT);

    }

}
