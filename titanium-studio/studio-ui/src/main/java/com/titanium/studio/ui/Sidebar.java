package com.titanium.studio.ui;

import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import java.io.File;

/**
 * Sidebar - Contains Asset Browser and Scene Graph panels
 */
public class Sidebar extends VBox {

    private final TreeView<String> assetBrowser;
    private final TreeView<String> sceneGraph;

    public Sidebar() {
        setSpacing(0);

        // Asset Browser
        TitledPane assetBrowserPane = new TitledPane();
        assetBrowserPane.setText("Asset Browser");
        assetBrowserPane.setCollapsible(true);
        assetBrowserPane.setExpanded(true);
        assetBrowser = createAssetBrowser();
        assetBrowserPane.setContent(assetBrowser);

        // Scene Graph
        TitledPane sceneGraphPane = new TitledPane();
        sceneGraphPane.setText("Scene Graph");
        sceneGraphPane.setCollapsible(true);
        sceneGraphPane.setExpanded(true);
        sceneGraph = createSceneGraph();
        sceneGraphPane.setContent(sceneGraph);

        getChildren().addAll(assetBrowserPane, sceneGraphPane);
    }

    private TreeView<String> createAssetBrowser() {
        TreeItem<String> root = new TreeItem<>("Assets", new ImageView());
        root.setExpanded(true);

        // Create sample structure
        TreeItem<String> models = new TreeItem<>("Models");
        models.getChildren().addAll(
            new TreeItem<>("Character.glb"),
            new TreeItem<>("Environment.fbx"),
            new TreeItem<>("Props.fbx")
        );
        root.getChildren().add(models);

        TreeItem<String> textures = new TreeItem<>("Textures");
        textures.getChildren().addAll(
            new TreeItem<>("Albedo.png"),
            new TreeItem<>("Normal.png"),
            new TreeItem<>("Roughness.png")
        );
        root.getChildren().add(textures);

        TreeItem<String> audio = new TreeItem<>("Audio");
        audio.getChildren().addAll(
            new TreeItem<>("Background.ogg"),
            new TreeItem<>("Footsteps.wav")
        );
        root.getChildren().add(audio);

        TreeView<String> tree = new TreeView<>(root);
        tree.setShowRoot(true);
        tree.getStyleClass().add("sidebar-tree");
        return tree;
    }

    private TreeView<String> createSceneGraph() {
        TreeItem<String> root = new TreeItem<>("Scene Root", new ImageView());
        root.setExpanded(true);

        // Create sample scene structure
        TreeItem<String> camera = new TreeItem<>("Main Camera");
        root.getChildren().add(camera);

        TreeItem<String> lights = new TreeItem<>("Lights");
        lights.getChildren().addAll(
            new TreeItem<>("Directional Light"),
            new TreeItem<>("Point Light 1"),
            new TreeItem<>("Point Light 2")
        );
        root.getChildren().add(lights);

        TreeItem<String> environment = new TreeItem<>("Environment");
        environment.getChildren().addAll(
            new TreeItem<>("Ground Plane"),
            new TreeItem<>("Skybox"),
            new TreeItem<>("Trees")
        );
        root.getChildren().add(environment);

        TreeItem<String> characters = new TreeItem<>("Characters");
        characters.getChildren().addAll(
            new TreeItem<>("Player"),
            new TreeItem<>("Enemy 1"),
            new TreeItem<>("Enemy 2")
        );
        root.getChildren().add(characters);

        TreeView<String> tree = new TreeView<>(root);
        tree.setShowRoot(true);
        tree.getStyleClass().add("sidebar-tree");
        return tree;
    }

    public TreeView<String> getAssetBrowser() {
        return assetBrowser;
    }

    public TreeView<String> getSceneGraph() {
        return sceneGraph;
    }
}
