package be.kdg.View.PlayerHistoryScreen;
import be.kdg.Main;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import java.util.List;

public class PlayerHistoryView extends BorderPane {
    Text playername = new Text("Player");
    Button goBackButton;
    TableView<List<String>> historyTable;
    Font font = Font.font("Arial", FontWeight.BOLD, Main.screenWidth*0.03);
  //  Font font2 = Font.font("Arial", Main.screenWidth*0.002);
    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 15px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;

    public PlayerHistoryView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        goBackButton = new Button("Go back");
        goBackButton.setStyle(buttonStyle);
        goBackButton.setOnMouseEntered(e -> goBackButton.setEffect(new DropShadow()));
        goBackButton.setOnMouseExited(e -> goBackButton.setEffect(null));
        historyTable = new TableView<>();
        setupTable();
    }


    private void setupTable() {
        String[] columnNames = {"Game Title", "Start Time", "End Time", "Total Play Time", "End Result", "Total Moves", "Avg Duration per Move"};
        for (int i = 0; i < columnNames.length; i++) {
            TableColumn<List<String>, String> column = new TableColumn<>(columnNames[i]);
            int colIndex = i;
            column.setCellValueFactory(cellData -> cellData.getValue().size() > colIndex ?
                    new SimpleStringProperty(cellData.getValue().get(colIndex)) : new SimpleStringProperty(""));
            historyTable.getColumns().add(column);
        }
    }

    public void displayHistory(ObservableList<List<String>> histories) {
        historyTable.setItems(histories);
    }

    private void layoutNodes() {
        setTop(playername);
        setAlignment(playername, Pos.TOP_CENTER);
        setMargin(playername, new Insets(Main.screenWidth * 0.005));
        playername.setFont(font);

        setCenter(historyTable);
        setMargin(historyTable, new Insets(Main.screenWidth * 0.001));
        historyTable.setMaxHeight(Main.screenHeight*0.75);
        historyTable.setMaxWidth(Main.screenWidth*0.55);
        setMargin(historyTable, new Insets(Main.screenWidth*0.03));

        setBottom(goBackButton);
        setAlignment(goBackButton, Pos.BOTTOM_LEFT);
        setMargin(goBackButton, new Insets(Main.screenWidth * 0.001));
        setBackground(new Background(new BackgroundImage(
                new javafx.scene.image.Image("img/History/playerHistory.png"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth, Main.screenHeight, false, false,
                false, false))));
    }

    public Button getGoBackButton() {
        return goBackButton;
    }
}
