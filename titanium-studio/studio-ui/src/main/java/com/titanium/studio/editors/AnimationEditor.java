package com.titanium.studio.editors;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

/**
 * Animation Editor - Skeletal animation and keyframe editing tool
 */
public class AnimationEditor extends VBox implements EditorTab {

    private final ToolBar toolBar;
    private final StackPane viewportPane;
    private final HBox timeline;

    public AnimationEditor() {
        setSpacing(0);
        setFillWidth(true);

        // Toolbar
        toolBar = new ToolBar();
        toolBar.getItems().addAll(
            new Button("Select"),
            new Button("Move Bone"),
            new Separator(),
            new Button("Add Keyframe"),
            new Button("Delete Keyframe"),
            new Separator(),
            new Button("Play"),
            new Button("Pause"),
            new Button("Stop"),
            new Separator(),
            new Label("Frame:"), new TextField("0") {{ setPrefWidth(50); }}
        );

        // 3D Viewport
        viewportPane = new StackPane();
        viewportPane.setStyle("-fx-background-color: #2d2d2d;");
        Label label = new Label("Animation Preview - LibGDX Canvas");
        label.setStyle("-fx-text-fill: #888; -fx-font-size: 16;");
        viewportPane.getChildren().add(label);

        // Timeline
        timeline = new HBox(5);
        timeline.setPadding(new Insets(5));
        timeline.setStyle("-fx-background-color: #333;");

        Button prevFrame = new Button("<");
        Button nextFrame = new Button(">");
        Slider frameSlider = new Slider(0, 100, 0);
        frameSlider.setPrefWidth(Double.MAX_VALUE);
        Label frameLabel = new Label("Frame: 0 / 100");

        timeline.getChildren().addAll(prevFrame, frameSlider, frameLabel, nextFrame);

        getChildren().addAll(toolBar, viewportPane, timeline);
    }

    @Override
    public String getTabName() {
        return "Animation Editor";
    }
}
