package com.titanium.engine.rendering;

/**
 * Graphics configuration for the rendering engine
 */
public class GraphicsConfiguration {

    public int targetWidth = 1920;
    public int targetHeight = 1080;
    public float fieldOfView = 67f;
    public boolean antialiasing = true;
    public boolean vsync = true;
    public int targetFPS = 60;

    // Rendering features
    public boolean shadows = true;
    public ShadowQuality shadowQuality = ShadowQuality.MEDIUM;
    public boolean hdr = true;
    public boolean bloom = false;
    public boolean pbr = true;
    public boolean instancing = true;

    // Rendering quality settings
    public float ambientLight = 0.3f;
    public float shadowDistance = 50f;
    public int shadowMapSize = 2048;
    public int shadowCascades = 4;

    // Anti-aliasing
    public int msaaSamples = 4;

    // Texture quality
    public int maxTextureSize = 4096;
    public boolean textureCompression = true;

    // Performance
    public boolean frustumCulling = true;
    public boolean occlusionCulling = false;
    public boolean lodEnabled = true;

    // Window settings
    public boolean fullscreen = false;
    public boolean borderless = false;
    public String title = "Titanium Engine";

    public enum ShadowQuality {
        DISABLED,
        LOW,
        MEDIUM,
        HIGH,
        ULTRA
    }

    /**
     * Create a builder for fluent configuration
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final GraphicsConfiguration config = new GraphicsConfiguration();

        public Builder resolution(int width, int height) {
            config.targetWidth = width;
            config.targetHeight = height;
            return this;
        }

        public Builder fieldOfView(float fov) {
            config.fieldOfView = fov;
            return this;
        }

        public Builder antialiasing(boolean enabled) {
            config.antialiasing = enabled;
            config.msaaSamples = enabled ? 4 : 0;
            return this;
        }

        public Builder shadows(boolean enabled) {
            config.shadows = enabled;
            return this;
        }

        public Builder shadowQuality(ShadowQuality quality) {
            config.shadowQuality = quality;
            return this;
        }

        public Builder hdr(boolean enabled) {
            config.hdr = enabled;
            return this;
        }

        public Builder bloom(boolean enabled) {
            config.bloom = enabled;
            return this;
        }

        public Builder pbr(boolean enabled) {
            config.pbr = enabled;
            return this;
        }

        public Builder fullscreen(boolean fullscreen) {
            config.fullscreen = fullscreen;
            return this;
        }

        public Builder vsync(boolean vsync) {
            config.vsync = vsync;
            return this;
        }

        public Builder title(String title) {
            config.title = title;
            return this;
        }

        public GraphicsConfiguration build() {
            return config;
        }
    }
}
