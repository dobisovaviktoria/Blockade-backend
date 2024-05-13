package be.kdg.View.OutliersScreen;

import be.kdg.Main;
import be.kdg.database.DBOperations;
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
        dataSeries1 = DBOperations.fetchDataForOutliers();
        System.out.println("fetching data ");
        scatterChart.getData().add(dataSeries1);

    }

    private void layoutNodes() {
        setTop(goBackButton);
        setCenter(scatterChart);
        setBottom(label);
        label.setAlignment(Pos.CENTER);
        scatterChart.setPrefSize(Main.screenWidth * 0.7, Main.screenHeight * 0.7);}

    /**
     * This method highlights the outliers in the dataSeries1 by applying a specific style to their nodes.
     * It uses the calculateOutliers method to identify the outliers and applies the style using applyOutlierStyle method.
     */
    private void highlightOutliers() {
        List<XYChart.Data<Number, Number>> outliers = DBOperations.calculateOutliers(dataSeries1);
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
