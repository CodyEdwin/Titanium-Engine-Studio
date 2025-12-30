package com.titanium.studio.editors;

import javafx.scene.layout.*;

/**
 * Base interface for all editor tabs
 */
public interface EditorTab {

    /**
     * Get the display name for this editor tab
     */
    String getTabName();

    /**
     * Get the icon name for this editor tab (optional)
     */
    default String getIconName() {
        return null;
    }

    /**
     * Called when editor is shown
     */
    default void onShow() {}

    /**
     * Called when editor is hidden
     */
    default void onHide() {}

    /**
     * Called when editor tab is closed
     */
    default void onClose() {}

    /**
     * Called when selection changes in the scene
     */
    default void onSelectionChanged(Object... selectedObjects) {}

    /**
     * Called to save editor content
     */
    default void save() {}

    /**
     * Check if editor has unsaved changes
     */
    default boolean hasUnsavedChanges() {
        return false;
    }
}
