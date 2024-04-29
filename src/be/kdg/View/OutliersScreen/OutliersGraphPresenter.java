package be.kdg.View.OutliersScreen;

import be.kdg.database.DBConnection;
import javafx.application.Platform;
import javafx.scene.chart.XYChart;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
            outliersGraphView.addDataPointTooltips();
        });
    }

    private void addEventHandlers() {

    }


    public XYChart.Series<Number, Number> getDataSeries1() {
        return outliersGraphView.getDataSeries1();
    }
}