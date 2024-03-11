package be.kdg.View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class BoardView extends GridPane {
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
        add(rollButton, 0, 0);
        add(rules, 0,1);
        add(saveAndQuit, 0, 2);

        setAlignment(Pos.CENTER_RIGHT);
        setHgap(10);
        setVgap(10);
    }


}