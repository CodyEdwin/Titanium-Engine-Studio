package com.titanium.studio.ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Orientation;
import com.titanium.studio.editors.*;

/**
 * Main Window - Root container for the editor interface
 *
 * Layout structure:
 * - Top: Menu bar
 * - Left: Sidebar (Asset Browser, Scene Graph)
 * - Center: Tabbed editor pane
 * - Right: Properties panel
 * - Bottom: Status bar
 */
public class MainWindow extends BorderPane {

    private final MenuBar menuBar;
    private final Sidebar sidebar;
    private final EditorPane editorPane;
    private final PropertiesPanel propertiesPanel;
    private final StatusBar statusBar;

    public MainWindow() {
        // Initialize components
        this.menuBar = new MenuBar();
        this.sidebar = new Sidebar();
        this.editorPane = new EditorPane();
        this.propertiesPanel = new PropertiesPanel();
        this.statusBar = new StatusBar();

        // Build layout
        buildMenuBar();
        setupLayout();

        // Setup drag and drop between panels
        setupDragDrop();
    }

    private void buildMenuBar() {
        // File menu
        Menu fileMenu = new Menu("File");
        fileMenu.getItems().addAll(
            createMenuItem("New Project", "Ctrl+N"),
            createMenuItem("Open Project", "Ctrl+O"),
            new SeparatorMenuItem(),
            createMenuItem("Import Asset", "Ctrl+I"),
            createMenuItem("Export Project", "Ctrl+E"),
            new SeparatorMenuItem(),
            createMenuItem("Settings", "Ctrl+,"),
            new SeparatorMenuItem(),
            createMenuItem("Exit", "Alt+F4")
        );

        // Edit menu
        Menu editMenu = new Menu("Edit");
        editMenu.getItems().addAll(
            createMenuItem("Undo", "Ctrl+Z"),
            createMenuItem("Redo", "Ctrl+Y"),
            new SeparatorMenuItem(),
            createMenuItem("Cut", "Ctrl+X"),
            createMenuItem("Copy", "Ctrl+C"),
            createMenuItem("Paste", "Ctrl+V"),
            new SeparatorMenuItem(),
            createMenuItem("Find", "Ctrl+F"),
            createMenuItem("Find and Replace", "Ctrl+H")
        );

        // Assets menu
        Menu assetsMenu = new Menu("Assets");
        assetsMenu.getItems().addAll(
            createMenuItem("Import Asset", null),
            createMenuItem("Refresh Assets", "F5"),
            new SeparatorMenuItem(),
            createMenuItem("Asset Manager", null)
        );

        // Tools menu
        Menu toolsMenu = new Menu("Tools");
        toolsMenu.getItems().addAll(
            createMenuItem("Level Editor", "F1"),
            createMenuItem("Material Editor", "F2"),
            createMenuItem("Animation Editor", "F3"),
            createMenuItem("Particle Editor", "F4"),
            createMenuItem("Shader Editor", "F5"),
            createMenuItem("Audio Editor", "F6"),
            createMenuItem("AI Behavior Editor", "F7"),
            new SeparatorMenuItem(),
            createMenuItem("Profiler", "F9"),
            createMenuItem("Debugger", "F10")
        );

        // Version Control menu
        Menu vcsMenu = new Menu("Version Control");
        vcsMenu.getItems().addAll(
            createMenuItem("Commit", "Ctrl+K"),
            createMenuItem("Push", "Ctrl+Shift+K"),
            createMenuItem("Pull", "Ctrl+T"),
            new SeparatorMenuItem(),
            createMenuItem("Branches", "Ctrl+B"),
            createMenuItem("Merge", "Ctrl+M"),
            new SeparatorMenuItem(),
            createMenuItem("History", "Ctrl+H")
        );

        // Build menu
        Menu buildMenu = new Menu("Build");
        buildMenu.getItems().addAll(
            createMenuItem("Build Project", "F6"),
            createMenuItem("Build and Run", "F7"),
            new SeparatorMenuItem(),
            createMenuItem("Package for Desktop", null),
            createMenuItem("Package for Android", null),
            createMenuItem("Package for Web", null),
            new SeparatorMenuItem(),
            createMenuItem("Build Settings", null)
        );

        // Window menu
        Menu windowMenu = new Menu("Window");
        windowMenu.getItems().addAll(
            createMenuItem("New Tab", "Ctrl+T"),
            new SeparatorMenuItem(),
            createMenuItem("Reset Layout", null),
            new SeparatorMenuItem(),
            createCheckMenuItem("Asset Browser", true),
            createCheckMenuItem("Scene Graph", true),
            createCheckMenuItem("Properties Panel", true),
            createCheckMenuItem("Console", true),
            createCheckMenuItem("Profiler", false)
        );

        // Help menu
        Menu helpMenu = new Menu("Help");
        helpMenu.getItems().addAll(
            createMenuItem("Documentation", "F1"),
            createMenuItem("Tutorials", null),
            new SeparatorMenuItem(),
            createMenuItem("API Reference", null),
            createMenuItem("Report Issue", null),
            new SeparatorMenuItem(),
            createMenuItem("About", null)
        );

        menuBar.getMenus().addAll(
            fileMenu, editMenu, assetsMenu, toolsMenu,
            vcsMenu, buildMenu, windowMenu, helpMenu
        );
    }

    private void setupLayout() {
        // Set top - menu bar
        setTop(menuBar);

        // Set left - sidebar with split divider
        SplitPane leftSplit = new SplitPane();
        leftSplit.setOrientation(Orientation.VERTICAL);
        leftSplit.getItems().addAll(sidebar.getAssetBrowser(), sidebar.getSceneGraph());
        leftSplit.setDividerPositions(0.4, 0.6);
        setLeft(leftSplit);

        // Set center - editor pane
        setCenter(editorPane);

        // Set right - properties panel
        setRight(propertiesPanel);

        // Set bottom - status bar
        setBottom(statusBar);
    }

    private void setupDragDrop() {
        // Setup drag and drop handlers for asset browser to editors
    }

    public void loadDefaultLayout() {
        // Load saved layout or set default
    }

    public void saveLayout() {
        // Save current layout preferences
    }

    private MenuItem createMenuItem(String text, String accelerator) {
        MenuItem item = new MenuItem(text);
        if (accelerator != null) {
            item.setAccelerator(javafx.scene.input.KeyCombination.keyCombination(accelerator));
        }
        item.setOnAction(e -> handleMenuAction(text));
        return item;
    }

    private CheckMenuItem createCheckMenuItem(String text, boolean selected) {
        CheckMenuItem item = new CheckMenuItem(text);
        item.setSelected(selected);
        return item;
    }

    private void handleMenuAction(String action) {
        switch (action) {
            case "New Project":
                // Open project wizard
                break;
            case "Level Editor":
                editorPane.openEditor(new LevelEditor());
                break;
            case "Material Editor":
                editorPane.openEditor(new MaterialEditor());
                break;
            case "Animation Editor":
                editorPane.openEditor(new AnimationEditor());
                break;
            case "Profiler":
                editorPane.openEditor(new ProfilerPanel());
                break;
            case "Settings":
                // Open settings dialog
                break;
        }
    }

    // Getters
    public MenuBar getMenuBar() { return menuBar; }
    public Sidebar getSidebar() { return sidebar; }
    public EditorPane getEditorPane() { return editorPane; }
    public PropertiesPanel getPropertiesPanel() { return propertiesPanel; }
    public StatusBar getStatusBar() { return statusBar; }
}
