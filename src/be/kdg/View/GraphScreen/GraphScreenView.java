package be.kdg.View.GraphScreen;

import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;


public class GraphScreenView extends BorderPane {

    private BarChart<String,Number> chart;
    private Button goBackButton;

    public GraphScreenView() {
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        goBackButton = new Button("Go Back");
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        this.chart = new BarChart<>(xAxis, yAxis);
    }

    private void layoutNodes() {
        this.setCenter(this.chart);
        this.setTop(goBackButton);

    }
    public BarChart<String, Number> getBarChart() {
        return chart;
    }

    public Button getGoBackButton() {
        return goBackButton;
    }
}
