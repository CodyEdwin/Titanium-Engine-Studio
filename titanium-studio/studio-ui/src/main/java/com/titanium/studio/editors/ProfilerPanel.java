package com.titanium.studio.editors;

import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

/**
 * Profiler Panel - Performance monitoring and analysis tool
 */
public class ProfilerPanel extends VBox implements EditorTab {

    private final LineChart<Number, Number> fpsChart;
    private final LineChart<Number, Number> memoryChart;
    private final TableView<String> systemTable;

    public ProfilerPanel() {
        setSpacing(10);
        setPadding(new Insets(10));

        // FPS Chart
        Label fpsLabel = new Label("Frame Rate");
        fpsLabel.setStyle("-fx-font-weight: bold;");

        fpsChart = new LineChart<>(new NumberAxis(), new NumberAxis());
        fpsChart.setPrefHeight(150);
        fpsChart.getStyleClass().add("profiler-chart");

        // Memory Chart
        Label memoryLabel = new Label("Memory Usage");
        memoryLabel.setStyle("-fx-font-weight: bold;");

        memoryChart = new LineChart<>(new NumberAxis(), new NumberAxis());
        memoryChart.setPrefHeight(150);
        memoryChart.getStyleClass().add("profiler-chart");

        // System breakdown table
        Label systemsLabel = new Label("Frame Time Breakdown");
        systemsLabel.setStyle("-fx-font-weight: bold;");

        systemTable = new TableView<>();
        systemTable.setPrefHeight(200);

        TableColumn<String, String> nameCol = new TableColumn<>("System");
        nameCol.setPrefWidth(150);

        TableColumn<String, String> timeCol = new TableColumn<>("Time (ms)");
        timeCol.setPrefWidth(100);

        TableColumn<String, String> percentCol = new TableColumn<>("%");
        percentCol.setPrefWidth(80);

        systemTable.getColumns().addAll(nameCol, timeCol, percentCol);

        // Summary stats
        HBox summaryBox = new HBox(20);
        summaryBox.setStyle("-fx-background-color: #333; -fx-padding: 10;");

        Label fpsStat = new Label("FPS: 60");
        Label drawCallsStat = new Label("Draw Calls: 142");
        Label trianglesStat = new Label("Triangles: 15.2K");
        Label entitiesStat = new Label("Entities: 1,234");

        fpsStat.setStyle("-fx-font-size: 14; -fx-font-weight: bold;");
        summaryBox.getChildren().addAll(fpsStat, drawCallsStat, trianglesStat, entitiesStat);

        getChildren().addAll(
            fpsLabel, fpsChart,
            memoryLabel, memoryChart,
            systemsLabel, systemTable,
            summaryBox
        );
    }

    @Override
    public String getTabName() {
        return "Profiler";
    }
}
