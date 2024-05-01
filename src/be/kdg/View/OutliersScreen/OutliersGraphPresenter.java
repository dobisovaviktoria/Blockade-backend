package be.kdg.View.OutliersScreen;
import javafx.application.Platform;
import javafx.scene.chart.XYChart;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class OutliersGraphPresenter {
    private OutliersGraphView outliersGraphView;

    public OutliersGraphPresenter(OutliersGraphView outliersGraphView) {
        this.outliersGraphView = outliersGraphView;
        try {
            updateView();
            addEventHandlers();
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle exceptions, possibly update the view with an error message
        }
    }

    private void updateView() throws SQLException {

        XYChart.Series<Number, Number> series = outliersGraphView.fetchData();
        Platform.runLater(() -> {
            outliersGraphView.getDataSeries1().getData().clear();
            outliersGraphView.getDataSeries1().getData().addAll(series.getData());
            //outliersGraphView.addDataPointTooltips();

        });
    }

    private void addEventHandlers() {

    }






}