package com.titanium.studio.ui;

import java.util.prefs.Preferences;

/**
 * Theme Manager - Manages editor appearance themes
 */
public class ThemeManager {

    private static Theme currentTheme = Theme.DARK;
    private static final Preferences prefs = Preferences.userNodeForPackage(ThemeManager.class);

    public enum Theme {
        DARK("Dark"),
        LIGHT("Light"),
        HIGH_CONTRAST("High Contrast");

        private final String displayName;

        Theme(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    public static void initialize() {
        // Load saved theme preference
        String savedTheme = prefs.get("theme", Theme.DARK.name());
        try {
            currentTheme = Theme.valueOf(savedTheme);
        } catch (IllegalArgumentException e) {
            currentTheme = Theme.DARK;
        }
    }

    public static Theme getCurrentTheme() {
        return currentTheme;
    }

    public static void setTheme(Theme theme) {
        currentTheme = theme;
        prefs.put("theme", theme.name());
    }

    public static String getCurrentStylesheet() {
        return "/com/titanium/studio/ui/themes/" + currentTheme.name().toLowerCase() + ".css";
    }

    public static void toggleTheme() {
        switch (currentTheme) {
            case DARK:
                setTheme(Theme.LIGHT);
                break;
            case LIGHT:
                setTheme(Theme.HIGH_CONTRAST);
                break;
            default:
                setTheme(Theme.DARK);
                break;
        }
    }
}
