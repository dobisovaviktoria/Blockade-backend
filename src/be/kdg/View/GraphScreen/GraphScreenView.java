package be.kdg.View.GraphScreen;

import javafx.geometry.Side;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.layout.BorderPane;

public class GraphScreenView extends BorderPane {

    private BarChart<String,Number> chart;


    public GraphScreenView() {
        initialiseNodes();
        layoutNodes();
    }



    private void initialiseNodes() {
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();
        this.chart = new BarChart<>(xAxis, yAxis);
    }
    private void layoutNodes() {
        this.setCenter(this.chart);

    }
    public BarChart<String, Number> getBarChart() {
        return chart;
    }
}
