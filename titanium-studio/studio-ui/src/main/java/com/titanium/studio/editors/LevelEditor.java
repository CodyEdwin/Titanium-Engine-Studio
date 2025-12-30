package com.titanium.studio.editors;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

/**
 * Level Editor - 3D scene editing tool
 */
public class LevelEditor extends VBox implements EditorTab {

    private final ToolBar toolBar;
    private final StackPane viewportContainer;
    private final Label viewportLabel;

    public LevelEditor() {
        setSpacing(0);
        setFillWidth(true);

        // Toolbar
        toolBar = createToolBar();

        // 3D Viewport Container (would embed LibGDX canvas here)
        viewportContainer = new StackPane();
        viewportContainer.setStyle("-fx-background-color: #2d2d2d;");
        viewportLabel = new Label("3D Viewport - LibGDX Canvas");
        viewportLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 16;");
        viewportContainer.getChildren().add(viewportLabel);

        // Toolbar at bottom for gizmo controls
        ToolBar bottomToolBar = createBottomToolBar();

        getChildren().addAll(toolBar, viewportContainer, bottomToolBar);
    }

    private ToolBar createToolBar() {
        ToolBar bar = new ToolBar();

        Button selectBtn = new Button("Select");
        Button moveBtn = new Button("Move");
        Button rotateBtn = new Button("Rotate");
        Button scaleBtn = new Button("Scale");

        ToggleGroup toolGroup = new ToggleGroup();
        selectBtn.setToggleGroup(toolGroup);
        moveBtn.setToggleGroup(toolGroup);
        rotateBtn.setToggleGroup(toolGroup);
        scaleBtn.setToggleGroup(toolGroup);

        selectBtn.setSelected(true);

        bar.getItems().addAll(
            selectBtn, moveBtn, rotateBtn, scaleBtn,
            new Separator(),
            new Button("Play"),
            new Button("Pause"),
            new Button("Stop"),
            new Separator(),
            new Button("Snap to Grid")
        );

        return bar;
    }

    private ToolBar createBottomToolBar() {
        ToolBar bar = new ToolBar();

        bar.getItems().addAll(
            new Label("X:"), new TextField("0") {{ setPrefWidth(60); }},
            new Label("Y:"), new TextField("0") {{ setPrefWidth(60); }},
            new Label("Z:"), new TextField("0") {{ setPrefWidth(60); }},
            new Separator(),
            new Label("Scale:"), new TextField("1") {{ setPrefWidth(60); }}
        );

        return bar;
    }

    @Override
    public String getTabName() {
        return "Level Editor";
    }

    @Override
    public void onSelectionChanged(Object... selectedObjects) {
        // Update property fields based on selection
    }
}
