package com.titanium.engine;

import com.titanium.engine.rendering.GraphicsConfiguration;
import com.titanium.engine.physics.PhysicsConfiguration;
import com.titanium.engine.audio.AudioConfiguration;
import com.titanium.engine.networking.NetworkConfiguration;
import com.titanium.engine.ai.AIConfiguration;

/**
 * Engine configuration holder class
 * Contains all configuration options for the game engine
 */
public class EngineConfiguration {

    public String gameName = "Titanium Game";
    public int targetWidth = 1920;
    public int targetHeight = 1080;
    public boolean fullscreen = false;
    public boolean vsync = true;
    public int targetFPS = 60;

    // Subsystem configurations
    public GraphicsConfiguration graphics = new GraphicsConfiguration();
    public PhysicsConfiguration physics = new PhysicsConfiguration();
    public AudioConfiguration audio = new AudioConfiguration();
    public NetworkConfiguration network = new NetworkConfiguration();
    public AIConfiguration ai = new AIConfiguration();

    // Builder pattern for easy configuration
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final EngineConfiguration config = new EngineConfiguration();

        public Builder gameName(String name) {
            config.gameName = name;
            return this;
        }

        public Builder resolution(int width, int height) {
            config.targetWidth = width;
            config.targetHeight = height;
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

        public Builder targetFPS(int fps) {
            config.targetFPS = fps;
            return this;
        }

        public Builder graphics(GraphicsConfiguration graphics) {
            config.graphics = graphics;
            return this;
        }

        public Builder physics(PhysicsConfiguration physics) {
            config.physics = physics;
            return this this;
        }

        public Builder audio(AudioConfiguration audio) {
            config.audio = audio;
            return this;
        }

        public Builder network(NetworkConfiguration network) {
            config.network = network;
            return this;
        }

        public Builder ai(AIConfiguration ai) {
            config.ai = ai;
            return this;
        }

        public EngineConfiguration build() {
            return config;
        }
    }
}
