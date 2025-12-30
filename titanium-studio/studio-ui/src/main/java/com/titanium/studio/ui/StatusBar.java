package com.titanium.studio.ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 * Status Bar - Displays editor state, build progress, and performance metrics
 */
public class StatusBar extends HBox {

    private final Label positionLabel;
    private final ProgressBar buildProgress;
    private final Label fpsLabel;
    private final Label memoryLabel;

    public StatusBar() {
        setStyle("-fx-background-color: #007acc; -fx-padding: 3 10 3 10;");
        setSpacing(0);

        // Position display
        positionLabel = new Label("X: 0.00  Y: 0.00  Z: 0.00");
        positionLabel.setStyle("-fx-text-fill: white;");

        // Build progress (hidden by default)
        buildProgress = new ProgressBar();
        buildProgress.setPrefWidth(200);
        buildProgress.setVisible(false);

        // FPS display
        fpsLabel = new Label("60 FPS");
        fpsLabel.setStyle("-fx-text-fill: white;");

        // Memory display
        memoryLabel = new Label("256 MB");
        memoryLabel.setStyle("-fx-text-fill: white;");

        // Spacer to push items to right
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(
            positionLabel,
            new Separator(Orientation.VERTICAL) {{ setStyle("-fx-pref-width: 1; -fx-background-color: #005a9e;"); }},
            buildProgress,
            new Separator(Orientation.VERTICAL) {{ setStyle("-fx-pref-width: 1; -fx-background-color: #005a9e;"); }},
            fpsLabel,
            new Separator(Orientation.VERTICAL) {{ setStyle("-fx-pref-width: 1; -fx-background-color: #005a9e;"); }},
            memoryLabel
        );
    }

    public void setPosition(float x, float y, float z) {
        positionLabel.setText(String.format("X: %.2f  Y: %.2f  Z: %.2f", x, y, z));
    }

    public void setFPS(int fps) {
        fpsLabel.setText(fps + " FPS");
    }

    public void setMemory(long usedMB, long totalMB) {
        memoryLabel.setText(usedMB + " MB / " + totalMB + " MB");
    }

    public void showBuildProgress(boolean show) {
        buildProgress.setVisible(show);
    }

    public void setBuildProgress(double progress) {
        buildProgress.setProgress(progress);
    }
}
