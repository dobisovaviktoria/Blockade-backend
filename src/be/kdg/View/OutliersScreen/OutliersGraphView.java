package be.kdg.View.OutliersScreen;

import be.kdg.Main;
import be.kdg.database.DBConnection;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.BorderPane;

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
    ScatterChart<Number, Number> scatterChart;
    XYChart.Series<Number, Number> dataSeries1;

    public OutliersGraphView() {
        initialiseNodes();
        layoutNodes();
        Platform.runLater(this::highlightOutliers);
        System.out.println("data retrieved");
    }

    private void initialiseNodes() {
        xAxis = new NumberAxis();
        xAxis.setLabel("Total Moves");
        yAxis = new NumberAxis();
        yAxis.setLabel("Average Duration");
        scatterChart = new ScatterChart<>(xAxis, yAxis);
        dataSeries1 = fetchData();
        scatterChart.getData().add(dataSeries1);

    }

    private void layoutNodes() {
        setCenter(scatterChart);
        scatterChart.setPrefSize(Main.screenWidth * 0.7, Main.screenHeight * 0.7);  // Adjusted to a proportion of screen size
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
        System.out.println(lowerBound + upperBound);
        List<XYChart.Data<Number, Number>> outliers = new ArrayList<>();
        for (XYChart.Data<Number, Number> data : series.getData()) {
            double y = data.getYValue().doubleValue();
            if (y < lowerBound || y > upperBound) {
                outliers.add(data);
                System.out.println("outliers added");
            }
            else{
                System.out.println("no outliers");
            }
        }
        return outliers;
    }

    private void highlightOutliers() {
        List<XYChart.Data<Number, Number>> outliers = calculateOutliers(dataSeries1);
        for (XYChart.Data<Number, Number> outlier : outliers) {
            outlier.nodeProperty().addListener((obs, oldNode, newNode) -> {
                if (newNode != null) {
                    applyOutlierStyle(newNode);
               //     System.out.println(" applied new node");
                }
            });
            if (outlier.getNode() != null) {
                applyOutlierStyle(outlier.getNode());
           //     System.out.println(" applied  node");
            }
        }
    }

    private void applyOutlierStyle(Node node) {
        node.setStyle("-fx-shape: 'M0 -5 L5 10 L-5 10 Z'; -fx-fill: black;");
        node.setScaleX(1.5);
        node.setScaleY(1.5);
       // System.out.println("Style Applied: " + node.getStyle());
    }


    public XYChart.Series<Number, Number> getDataSeries1() {
        return dataSeries1;
    }
}
