package be.kdg.View.OutliersScreen;

import be.kdg.Main;
import be.kdg.database.DBConnection;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Circle;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OutliersGraphView extends BorderPane {
    NumberAxis xAxis;
    NumberAxis yAxis;
    HBox label;
    private Button goBackButton;
    ScatterChart<Number, Number> scatterChart;
    XYChart.Series<Number, Number> dataSeries1;

    public OutliersGraphView() {
        initialiseNodes();
        layoutNodes();
        Platform.runLater(this::highlightOutliers);
    }

    private void initialiseNodes() {
        goBackButton = new Button("Go Back");
        xAxis = new NumberAxis();
        xAxis.setLabel("Total Moves");

        yAxis = new NumberAxis();
        yAxis.setLabel("Average Duration");

        label = new HBox(1);

        Circle circle = new Circle(5); // Set the radius of the circle
        circle.setFill(Color.TOMATO);

        Polygon triangle = new Polygon();
        triangle.getPoints().addAll(0.0, 10.0, 10.0, 10.0, 5.0, 0.0);
        triangle.setFill(Color.GREEN);

        Label outliers = new Label("Outliers");
        Label normal = new Label("Normal Data");
        Label spacing = new Label("          ");
        label.getChildren().addAll(circle, normal, spacing, triangle, outliers);

        scatterChart = new ScatterChart<>(xAxis, yAxis);
        dataSeries1 = fetchData();
        scatterChart.getData().add(dataSeries1);

    }

    private void layoutNodes() {
        setTop(goBackButton);
        setCenter(scatterChart);
        setBottom(label);
        label.setAlignment(Pos.CENTER);
        scatterChart.setPrefSize(Main.screenWidth * 0.7, Main.screenHeight * 0.7);  // Adjusted to a proportion of screen size
    }

    /**
     * Fetches data from the database and creates a series for a scatter chart.
     * The series contains the total number of moves and the average move duration for each player.
     *
     * @return XYChart.Series<Number, Number> containing the data for the scatter chart.
     */
    public XYChart.Series<Number, Number> fetchData() {
        String sql = """
                SELECT p.player_name,
                       COUNT(m.move_id) AS total_moves,
                       AVG(m.move_duration) AS avg_move_duration
                FROM player p
                JOIN moves m ON m.player_id = p.id
                GROUP BY p.player_name;
                """;

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int totalMoves = rs.getInt("total_moves");
                double avgMoveDuration = rs.getDouble("avg_move_duration");
                series.getData().add(new XYChart.Data<>(totalMoves, avgMoveDuration));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return series;

    }

    /**
     * Calculates the outliers in a given series of XYChart data.
     *
     * @param series The series of XYChart data to calculate outliers from.
     * @return A list of XYChart data representing the outliers.
     */
    private List<XYChart.Data<Number, Number>> calculateOutliers(XYChart.Series<Number, Number> series) {
        List<Double> yValues = new ArrayList<>();
        for (XYChart.Data<Number, Number> data : series.getData()) {
            yValues.add(data.getYValue().doubleValue());
        }

        Collections.sort(yValues);
        double q1 = yValues.get(yValues.size() / 4);
        double q3 = yValues.get((int) (yValues.size() * 0.75));
        double iqr = q3-q1;
        double lowerBound = q1 - 1.5 * iqr;
        double upperBound = q3 + 1.5 * iqr;
        List<XYChart.Data<Number, Number>> outliers = new ArrayList<>();
        for (XYChart.Data<Number, Number> data : series.getData()) {
            double y = data.getYValue().doubleValue();
            if (y < lowerBound || y > upperBound) {
                outliers.add(data);
            }
            else{
            }
        }
        return outliers;
    }

    /**
     * This method highlights the outliers in the dataSeries1 by applying a specific style to their nodes.
     * It uses the calculateOutliers method to identify the outliers and applies the style using applyOutlierStyle method.
     */
    private void highlightOutliers() {
        List<XYChart.Data<Number, Number>> outliers = calculateOutliers(dataSeries1);
        for (XYChart.Data<Number, Number> outlier : outliers) {
            outlier.nodeProperty().addListener((obs, oldNode, newNode) -> {
                if (newNode != null) {
                    applyOutlierStyle(newNode);
                }
            });
            if (outlier.getNode() != null) {
                applyOutlierStyle(outlier.getNode());
            }
        }
    }

    /**
     * Applies a specific style to the given node to highlight it as an outlier.
     * The style includes a custom shape and a green background color with increased scaling.
     *
     * @param node The node to apply the outlier style to.
     */
    private void applyOutlierStyle(Node node) {
        node.setStyle("-fx-shape: 'M0 -5 L5 10 L-5 10 Z'; -fx-background-color: green");
        node.setScaleX(1.5);
        node.setScaleY(1.5);
    }


    public XYChart.Series<Number, Number> getDataSeries1() {
        return dataSeries1;
    }

    public Button getGoBackButton() {
        return goBackButton;
    }
}
