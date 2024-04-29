package be.kdg.View.OutliersScreen;

import be.kdg.Main;
import be.kdg.database.DBConnection;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class OutliersGraphView extends BorderPane {

    NumberAxis xAxis;
    NumberAxis yAxis;
    ScatterChart scatterChart;
    XYChart.Series dataSeries1;

    public OutliersGraphView() {
        initialiseNodes();
        layoutNodes();
        addDataPointTooltips();
    }


    private void initialiseNodes() {
        xAxis = new NumberAxis();
        xAxis.setLabel("Total moves");
        yAxis = new NumberAxis();
        yAxis.setLabel("Average duration");
        scatterChart = new ScatterChart<>(xAxis, yAxis);
        dataSeries1 = fetchData();
        dataSeries1.setName("Player Performance");
        scatterChart.getData().add(dataSeries1);
    }

    private void layoutNodes() {
        setCenter(scatterChart);
        scatterChart.maxWidth(Main.screenWidth * 0.07);
        scatterChart.maxHeight(Main.screenHeight * 0.07);

    }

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
        series.setName("Player Performance");
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String playerName = rs.getString("player_name");
                int totalMoves = rs.getInt("total_moves");
                double avgMoveDuration = rs.getDouble("avg_move_duration");
                XYChart.Data<Number, Number> data = new XYChart.Data<>(totalMoves, avgMoveDuration, playerName);
                series.getData().add(data);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return series;
    }

    public void addDataPointTooltips() {
        // Explicit casting might be needed if the compiler can't infer the type
        scatterChart.getData().forEach(series -> {
            XYChart.Series<Number, Number> typedSeries = (XYChart.Series<Number, Number>) series;
            for (XYChart.Data<Number, Number> data : typedSeries.getData()) {
                Node node = data.getNode();
                if (node != null) {
                    installTooltip(data, node);
                } else {
                    // Ensure tooltip is installed when node becomes available
                    data.nodeProperty().addListener((observable, oldValue, newValue) -> {
                        if (newValue != null) {
                            installTooltip(data, newValue);
                        }
                    });
                }
            }
        });
    }

    private void installTooltip(XYChart.Data<Number, Number> data, Node node) {
        Tooltip tooltip = new Tooltip("Player: " + data.getExtraValue() + "\nX: " + data.getXValue() + ", Y: " + data.getYValue());
        Tooltip.install(node, tooltip);
    }

    public NumberAxis getxAxis() {
        return xAxis;
    }

    public NumberAxis getyAxis() {
        return yAxis;
    }

    public ScatterChart getScatterChart() {
        return scatterChart;
    }

    public XYChart.Series getDataSeries1() {
        return dataSeries1;
    }
}


