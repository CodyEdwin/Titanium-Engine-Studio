package com.titanium.studio.editors;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;

/**
 * Material Editor - Texture and PBR material editing tool
 */
public class MaterialEditor extends SplitPane implements EditorTab {

    private final VBox leftPanel;
    private final StackPane previewPane;
    private final VBox rightPanel;

    public MaterialEditor() {
        setOrientation(HORIZONTAL);

        // Left panel - Material properties
        leftPanel = createPropertiesPanel();

        // Center - Preview viewport
        previewPane = new StackPane();
        previewPane.setStyle("-fx-background-color: #2d2d2d;");
        Label previewLabel = new Label("Material Preview - LibGDX Canvas");
        previewLabel.setStyle("-fx-text-fill: #888; -fx-font-size: 16;");
        previewPane.getChildren().add(previewLabel);

        // Right panel - PBR parameters
        rightPanel = createPBRPanel();

        setDividerPositions(0.25, 0.65);

        getItems().addAll(leftPanel, previewPane, rightPanel);
    }

    private VBox createPropertiesPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));

        TitledPane texturesPane = new TitledPane();
        texturesPane.setText("Textures");
        VBox texturesContent = new VBox(5);

        texturesContent.getChildren().addAll(
            createTextureSlot("Albedo", "albedo.png"),
            createTextureSlot("Normal", "normal.png"),
            createTextureSlot("Metallic", "metallic.png"),
            createTextureSlot("Roughness", "roughness.png"),
            createTextureSlot("AO", "ao.png"),
            createTextureSlot("Emissive", "emissive.png")
        );

        texturesPane.setContent(texturesContent);
        panel.getChildren().add(texturesPane);

        return panel;
    }

    private HBox createTextureSlot(String label, String path) {
        HBox slot = new HBox(10);
        slot.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        Button btn = new Button("...");
        btn.setPrefWidth(30);

        Label lbl = new Label(label);

        TextField pathField = new TextField(path);
        pathField.setEditable(false);

        slot.getChildren().addAll(btn, lbl, pathField);
        return slot;
    }

    private VBox createPBRPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));

        // Albedo color
        TitledPane albedoPane = new TitledPane();
        albedoPane.setText("Albedo");
        ColorPicker colorPicker = new ColorPicker();
        colorPicker.setValue(javafx.scene.paint.Color.WHITE);
        albedoPane.setContent(colorPicker);
        panel.getChildren().add(albedoPane);

        // Metallic slider
        TitledPane metallicPane = new TitledPane();
        metallicPane.setText("Metallic");
        Slider metallicSlider = new Slider(0, 1, 0);
        metallicPane.setContent(metallicSlider);
        panel.getChildren().add(metallicPane);

        // Roughness slider
        TitledPane roughnessPane = new TitledPane();
        roughnessPane.setText("Roughness");
        Slider roughnessSlider = new Slider(0, 1, 0.5);
        roughnessPane.setContent(roughnessSlider);
        panel.getChildren().add(roughnessPane);

        // Emissive intensity
        TitledPane emissivePane = new TitledPane();
        emissivePane.setText("Emissive Intensity");
        Slider emissiveSlider = new Slider(0, 10, 0);
        emissivePane.setContent(emissiveSlider);
        panel.getChildren().add(emissivePane);

        return panel;
    }

    @Override
    public String getTabName() {
        return "Material Editor";
    }
}
