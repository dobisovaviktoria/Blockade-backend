package be.kdg.View.PlayerHistoryScreen;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import java.sql.SQLException;

public class PlyerHistoryScreenView extends BorderPane {
    Button goBackButton;
    GridPane playerHistoryGrid;
    Font font = Font.font("Arial", FontWeight.BOLD, 20);
    Font font2 = Font.font("Arial", 14);

    private static final String buttonStyle = """
                -fx-background-color: #170711;
                -fx-text-fill: white;
                -fx-font-size: 20px;
                -fx-padding: 8px 15px;
                -fx-border-radius: 20px;
                -fx-background-radius: 20px;
            """;


    public playerHistory() throws SQLException {
        initialiseNodes();
        layoutNodes();
    }

    private void layoutNodes() {
    }

    public void initialiseNodes() throws SQLException {
        goBackButton = new Button("Go back");
        goBackButton.setStyle(buttonStyle);
        goBackButton.setOnMouseEntered(e -> goBackButton.setEffect(new DropShadow()));
        goBackButton.setOnMouseExited(e -> goBackButton.setEffect(null));

        playerHistoryGrid = new GridPane();
        playerHistoryGrid.setAlignment(Pos.CENTER);
        playerHistoryGrid.setHgap(20);
        playerHistoryGrid.setVgap(10);

        // Add column titles
        Text startTime = new Text("Start Time");
        Text endTime = new Text("End Time");
        Text duration = new Text("Game Durations");
        Text endResuld = new Text("End Result");
        Text totalMoves = new Text ("Total Moves");
        Text avgDurationPerMove = new Text("Avg duration per move(Secs)");

        rankTitle.setFont(font);
        playerTitle.setFont(font);
        winsTitle.setFont(font);
        percentageTitle.setFont(font);
        durationTitle.setFont(font);
        avgNMoves.setFont(font);

        playerHistoryGrid.addRow(0, rankTitle, playerTitle, winsTitle, percentageTitle, avgNMoves, durationTitle); // Fixed ordering of columns
        {
}
