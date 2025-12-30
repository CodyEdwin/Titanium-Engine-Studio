package com.titanium.engine;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.titanium.engine.ecs.ECSManager;
import com.titanium.engine.rendering.RenderingEngine;
import com.titanium.engine.physics.PhysicsEngine;
import com.titanium.engine.audio.AudioEngine;
import com.titanium.engine.networking.NetworkEngine;
import com.titanium.engine.ai.AIEngine;

/**
 * Titanium Engine - Core game engine class
 *
 * This is the main entry point for the game engine, coordinating all subsystems
 * including rendering, physics, audio, networking, and AI.
 */
public class TitaniumEngine implements ApplicationListener {

    private static TitaniumEngine instance;
    private EngineState state = EngineState.CREATED;

    // Engine subsystems
    private ECSManager ecsManager;
    private RenderingEngine renderingEngine;
    private PhysicsEngine physicsEngine;
    private AudioEngine audioEngine;
    private NetworkEngine networkEngine;
    private AIEngine aiEngine;

    // Game configuration
    private EngineConfiguration configuration;

    public enum EngineState {
        CREATED,
        INITIALIZING,
        INITIALIZED,
        RUNNING,
        PAUSED,
        STOPPED
    }

    private TitaniumEngine() {
        // Private constructor for singleton
    }

    public static TitaniumEngine getInstance() {
        if (instance == null) {
            instance = new TitaniumEngine();
        }
        return instance;
    }

    /**
     * Initialize the engine with the given configuration
     */
    public void initialize(EngineConfiguration config) {
        this.configuration = config;
        this.state = EngineState.INITIALIZING;

        // Initialize subsystems in dependency order
        this.ecsManager = new ECSManager();
        this.ecsManager.initialize();

        this.renderingEngine = new RenderingEngine();
        this.renderingEngine.initialize(config.graphics);

        this.physicsEngine = new PhysicsEngine();
        this.physicsEngine.initialize(config.physics);

        this.audioEngine = new AudioEngine();
        this.audioEngine.initialize(config.audio);

        this.networkEngine = new NetworkEngine();
        this.networkEngine.initialize(config.network);

        this.aiEngine = new AIEngine();
        this.aiEngine.initialize(config.ai);

        this.state = EngineState.INITIALIZED;
    }

    @Override
    public void create() {
        if (state == EngineState.CREATED) {
            throw new IllegalStateException("Engine must be initialized before create()");
        }
        state = EngineState.RUNNING;

        // Initialize all subsystems
        ecsManager.create();
        renderingEngine.create();
        physicsEngine.create();
        audioEngine.create();
        networkEngine.create();
        aiEngine.create();
    }

    @Override
    public void resize(int width, int height) {
        renderingEngine.resize(width, height);
    }

    @Override
    public void render() {
        if (state != EngineState.RUNNING && state != EngineState.PAUSED) {
            return;
        }

        float deltaTime = Gdx.graphics.getDeltaTime();

        // Update all subsystems
        aiEngine.update(deltaTime);
        physicsEngine.update(deltaTime);
        ecsManager.update(deltaTime);
        renderingEngine.render(deltaTime);
        audioEngine.update(deltaTime);
        networkEngine.update(deltaTime);
    }

    @Override
    public void pause() {
        state = EngineState.PAUSED;
    }

    @Override
    public void resume() {
        state = EngineState.RUNNING;
    }

    @Override
    public void dispose() {
        state = EngineState.STOPPED;

        // Dispose subsystems in reverse order
        networkEngine.dispose();
        audioEngine.dispose();
        renderingEngine.dispose();
        physicsEngine.dispose();
        ecsManager.dispose();
    }

    // Getters for subsystems
    public ECSManager getEcsManager() { return ecsManager; }
    public RenderingEngine getRenderingEngine() { return renderingEngine; }
    public PhysicsEngine getPhysicsEngine() { return physicsEngine; }
    public AudioEngine getAudioEngine() { return audioEngine; }
    public NetworkEngine getNetworkEngine() { return networkEngine; }
    public AIEngine getAIEngine() { return aiEngine; }
    public EngineState getState() { return state; }
    public EngineConfiguration getConfiguration() { return configuration; }

    /**
     * Create a headless application for server-side or testing use
     */
    public static HeadlessApplication createHeadless(TitaniumEngine engine, EngineConfiguration config) {
        engine.initialize(config);
        return new HeadlessApplication(engine);
    }
}
