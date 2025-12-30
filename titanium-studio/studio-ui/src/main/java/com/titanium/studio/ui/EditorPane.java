package com.titanium.studio.ui;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import com.titanium.studio.editors.*;

/**
 * EditorPane - Central tabbed area for active editors and previews
 */
public class EditorPane extends TabPane {

    public EditorPane() {
        setTabClosingPolicy(TabClosingPolicy.ALL_TABS);
        setStyle("-fx-background-color: #1e1e1e;");

        // Open default editor (Level Editor)
        openEditor(new LevelEditor());
    }

    public void openEditor(EditorTab editor) {
        // Check if editor of same type already exists
        for (Tab tab : getTabs()) {
            if (tab.getContent() == editor) {
                getSelectionModel().select(tab);
                return;
            }
        }

        // Create tab with editor
        Tab tab = new Tab();
        tab.setText(editor.getTabName());
        tab.setContent(editor);
        tab.setOnClosed(e -> editor.onClose());

        getTabs().add(tab);
        getSelectionModel().select(tab);
    }

    public void closeEditor(EditorTab editor) {
        for (Tab tab : getTabs()) {
            if (tab.getContent() == editor) {
                getTabs().remove(tab);
                return;
            }
        }
    }

    public void closeAllEditors() {
        getTabs().clear();
    }

    public EditorTab getCurrentEditor() {
        Tab selected = getSelectionModel().getSelectedItem();
        if (selected != null) {
            return (EditorTab) selected.getContent();
        }
        return null;
    }
}
