package be.kdg.View.PlayerHistoryScreen;

import be.kdg.Main;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.util.List;

public class PlayerHistoryView extends BorderPane {
    private Text playerHistory;
    private Button goBackButton;
    private TableView<List<String>> historyTable;
    private ComboBox<String> playerNameComboBox;
    private Button filterButton;
    private Font font = Font.font("Arial", FontWeight.BOLD, Main.screenWidth * 0.3);
    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 12px;
                -fx-padding: 8px 5px;
                -fx-border-radius: 10px;
                -fx-background-radius: 10px;
            """;

    public PlayerHistoryView() {
        initializeNodes();
        layoutNodes();
    }

    private void initializeNodes() {
        playerHistory = new Text("Player's history");
        goBackButton = new Button("Go back");
        historyTable = new TableView<>();
        playerNameComboBox = new ComboBox<>();
        filterButton = new Button("Filter");

        setupTable();
    }

    private void setupTable() {
        String[] columnNames = {"Player Name", "Game ID", "Start Time", "Winner", "Duration", "Number of Moves", "Average Move Duration"};
        for (int i = 0; i < columnNames.length; i++) {
            TableColumn<List<String>, String> column = new TableColumn<>(columnNames[i]);
            int colIndex = i;
            column.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().size() > colIndex ? cellData.getValue().get(colIndex) : ""));
            historyTable.getColumns().add(column);
        }
    }

    public void setPlayerNames(ObservableList<String> playerNames) {
        playerNameComboBox.setItems(playerNames);
    }

    public void displayHistory(ObservableList<List<String>> histories) {
        historyTable.setItems(histories);
    }

    private void layoutNodes() {
        setTop(playerHistory);
        setAlignment(playerHistory, Pos.TOP_CENTER);
        setMargin(playerHistory, new Insets(Main.screenWidth * 0.05));
        playerHistory.setFont(font);

        VBox topContainer = new VBox(10, playerNameComboBox, filterButton);
        setTop(topContainer);

        setCenter(historyTable);
        setMargin(historyTable, new Insets(Main.screenWidth * 0.001));
        historyTable.setMaxHeight(Main.screenHeight * 0.75);
        historyTable.setMaxWidth(Main.screenWidth * 0.55);

        setBottom(goBackButton);
        setAlignment(goBackButton, Pos.BOTTOM_LEFT);
        setMargin(goBackButton, new Insets(Main.screenWidth * 0.001));

        playerNameComboBox.setStyle(buttonStyle);
        goBackButton.setStyle(buttonStyle);
        filterButton.setStyle(buttonStyle);

        setBackground(new Background(new BackgroundImage(
                new javafx.scene.image.Image("img/History/playerHistory.png"),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(Main.screenWidth, Main.screenHeight, false, false,
                false, false))));
    }

    public Button getGoBackButton() {
        return goBackButton;
    }

    public ComboBox<String> getPlayerNameComboBox() {
        return playerNameComboBox;
    }

    public Button getFilterButton() {
        return filterButton;
    }
}
