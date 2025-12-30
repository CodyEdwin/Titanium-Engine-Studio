package com.titanium.studio.ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

/**
 * Properties Panel - Context-sensitive property editor for selected objects
 */
public class PropertiesPanel extends VBox {

    private final VBox contentArea;

    public PropertiesPanel() {
        setPrefWidth(300);
        setStyle("-fx-background-color: #252526;");

        // Header
        Label header = new Label("Properties");
        header.setStyle("-fx-font-weight: bold; -fx-padding: 5; -fx-background-color: #333;");

        // Content area
        contentArea = new VBox();
        contentArea.setPadding(new Insets(10));
        contentArea.setSpacing(5);

        // Initial content
        showDefaultProperties();

        getChildren().addAll(header, contentArea);
    }

    private void showDefaultProperties() {
        contentArea.getChildren().clear();

        // Selected object name
        contentArea.getChildren().add(new Label("Name: Player"));
        contentArea.getChildren().add(new TextField("Player") {{ setEditable(false); }});

        // Transform section
        TitledPane transformPane = new TitledPane();
        transformPane.setText("Transform");
        transformPane.setExpanded(true);

        GridPane transformGrid = new GridPane();
        transformGrid.setHgap(5);
        transformGrid.setVgap(5);

        transformGrid.add(new Label("Position"), 0, 0);
        transformGrid.add(new TextField("0.00") {{ setPrefWidth(60); }}, 1, 0);
        transformGrid.add(new TextField("0.00") {{ setPrefWidth(60); }}, 2, 0);
        transformGrid.add(new TextField("0.00") {{ setPrefWidth(60); }}, 3, 0);

        transformGrid.add(new Label("Rotation"), 0, 1);
        transformGrid.add(new TextField("0") {{ setPrefWidth(60); }}, 1, 1);
        transformGrid.add(new TextField("0") {{ setPrefWidth(60); }}, 2, 1);
        transformGrid.add(new TextField("0") {{ setPrefWidth(60); }}, 3, 1);

        transformGrid.add(new Label("Scale"), 0, 2);
        transformGrid.add(new TextField("1.00") {{ setPrefWidth(60); }}, 1, 2);
        transformGrid.add(new TextField("1.00") {{ setPrefWidth(60); }}, 2, 2);
        transformGrid.add(new TextField("1.00") {{ setPrefWidth(60); }}, 3, 2);

        transformPane.setContent(transformGrid);
        contentArea.getChildren().add(transformPane);

        // Components section
        TitledPane componentsPane = new TitledPane();
        componentsPane.setText("Components");
        componentsPane.setExpanded(true);

        VBox componentsList = new VBox(2);
        componentsList.getChildren().addAll(
            new Label("Transform (Component)"),
            new Label("RigidBody (Physics)"),
            new Label("CharacterController (AI)"),
            new Label("MeshRenderer (Rendering)")
        );

        componentsPane.setContent(componentsList);
        contentArea.getChildren().add(componentsPane);
    }

    public void showProperties(Object selectedObject) {
        // Update properties panel based on selected object
        showDefaultProperties();
    }
}
