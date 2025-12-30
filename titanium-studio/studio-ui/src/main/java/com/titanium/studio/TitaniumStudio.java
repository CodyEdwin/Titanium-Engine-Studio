package com.titanium.studio;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.titanium.studio.ui.MainWindow;
import com.titanium.studio.ui.ThemeManager;

/**
 * Titanium Studio - Main Application Entry Point
 *
 * A professional-grade game development IDE built on JavaFX
 * with integrated LibGDX rendering preview.
 */
public class TitaniumStudio extends Application {

    private static TitaniumStudio instance;
    private MainWindow mainWindow;
    private Stage primaryStage;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        instance = this;
        this.primaryStage = stage;

        // Initialize theme
        ThemeManager.initialize();

        // Create main window
        mainWindow = new MainWindow();

        // Setup scene
        Scene scene = new Scene(mainWindow, 1920, 1080);
        scene.getStylesheets().add(ThemeManager.getCurrentStylesheet());

        // Configure stage
        stage.setTitle("Titanium Studio - Game Development Suite");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        // Load default layout
        mainWindow.loadDefaultLayout();
    }

    @Override
    public void stop() {
        if (mainWindow != null) {
            mainWindow.saveLayout();
        }
    }

    public static TitaniumStudio getInstance() {
        return instance;
    }

    public MainWindow getMainWindow() {
        return mainWindow;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }
}
