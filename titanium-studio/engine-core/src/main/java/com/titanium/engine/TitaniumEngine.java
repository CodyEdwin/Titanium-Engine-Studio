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
import com.titanium.common.Preconditions;
import com.titanium.common.Logger;

/**
 * Titanium Engine - Core game engine class
 *
 * This is the main entry point for the game engine, coordinating all subsystems
 * including rendering, physics, audio, networking, and AI.
 *
 * @author Titanium Engine Team
 * @version 1.0.0-alpha
 */
public class TitaniumEngine implements ApplicationListener {

    private static final Logger LOG = Logger.getLogger(TitaniumEngine.class);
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

    /**
     * Engine state enumeration
     */
    public enum EngineState {
        CREATED,
        INITIALIZING,
        INITIALIZED,
        RUNNING,
        PAUSED,
        STOPPED
    }

    /**
     * Private constructor for singleton pattern
     */
    private TitaniumEngine() {
        // Private constructor for singleton
    }

    /**
     * Get the singleton instance of the engine
     *
     * @return the TitaniumEngine instance
     */
    public static TitaniumEngine getInstance() {
        if (instance == null) {
            synchronized (TitaniumEngine.class) {
                if (instance == null) {
                    instance = new TitaniumEngine();
                }
            }
        }
        return instance;
    }

    /**
     * Initialize the engine with the given configuration
     *
     * @param config the engine configuration
     * @throws IllegalArgumentException if config is null
     */
    public void initialize(EngineConfiguration config) {
        Preconditions.requireNotNull(config, "Engine configuration cannot be null");

        this.configuration = config;
        this.state = EngineState.INITIALIZING;

        LOG.info("Initializing Titanium Engine v1.0.0-alpha");

        try {
            // Initialize subsystems in dependency order
            this.ecsManager = new ECSManager();
            this.ecsManager.initialize();
            LOG.debug("ECS Manager initialized");

            this.renderingEngine = new RenderingEngine();
            this.renderingEngine.initialize(config.graphics);
            LOG.debug("Rendering Engine initialized");

            this.physicsEngine = new PhysicsEngine();
            this.physicsEngine.initialize(config.physics);
            LOG.debug("Physics Engine initialized");

            this.audioEngine = new AudioEngine();
            this.audioEngine.initialize(config.audio);
            LOG.debug("Audio Engine initialized");

            this.networkEngine = new NetworkEngine();
            this.networkEngine.initialize(config.network);
            LOG.debug("Network Engine initialized");

            this.aiEngine = new AIEngine();
            this.aiEngine.initialize(config.ai);
            LOG.debug("AI Engine initialized");

            this.state = EngineState.INITIALIZED;
            LOG.info("Titanium Engine initialized successfully");

        } catch (Exception e) {
            LOG.error("Failed to initialize Titanium Engine", e);
            this.state = EngineState.CREATED;
            throw new RuntimeException("Engine initialization failed", e);
        }
    }

    @Override
    public void create() {
        if (state == EngineState.CREATED) {
            String message = "Engine must be initialized before create() is called";
            LOG.error(message);
            throw new IllegalStateException(message);
        }

        if (state != EngineState.INITIALIZED) {
            String message = "Engine is not in INITIALIZED state. Current state: " + state;
            LOG.error(message);
            throw new IllegalStateException(message);
        }

        state = EngineState.RUNNING;
        LOG.info("Starting Titanium Engine subsystems");

        try {
            // Initialize all subsystems
            ecsManager.create();
            LOG.debug("ECS Manager created");

            renderingEngine.create();
            LOG.debug("Rendering Engine created");

            physicsEngine.create();
            LOG.debug("Physics Engine created");

            audioEngine.create();
            LOG.debug("Audio Engine created");

            networkEngine.create();
            LOG.debug("Network Engine created");

            aiEngine.create();
            LOG.debug("AI Engine created");

            LOG.info("Titanium Engine started successfully");

        } catch (Exception e) {
            LOG.error("Failed to start Titanium Engine subsystems", e);
            throw new RuntimeException("Engine startup failed", e);
        }
    }

    @Override
    public void resize(int width, int height) {
        if (renderingEngine != null) {
            renderingEngine.resize(width, height);
        }
    }

    @Override
    public void render() {
        if (state != EngineState.RUNNING && state != EngineState.PAUSED) {
            return;
        }

        try {
            float deltaTime = Gdx.graphics.getDeltaTime();

            // Update all subsystems in order of dependency
            if (aiEngine != null) {
                aiEngine.update(deltaTime);
            }

            if (physicsEngine != null) {
                physicsEngine.update(deltaTime);
            }

            if (ecsManager != null) {
                ecsManager.update(deltaTime);
            }

            if (renderingEngine != null) {
                renderingEngine.render(deltaTime);
            }

            if (audioEngine != null) {
                audioEngine.update(deltaTime);
            }

            if (networkEngine != null) {
                networkEngine.update(deltaTime);
            }

        } catch (Exception e) {
            LOG.error("Error during engine update", e);
        }
    }

    @Override
    public void pause() {
        if (state == EngineState.RUNNING) {
            state = EngineState.PAUSED;
            LOG.info("Engine paused");
        }
    }

    @Override
    public void resume() {
        if (state == EngineState.PAUSED) {
            state = EngineState.RUNNING;
            LOG.info("Engine resumed");
        }
    }

    @Override
    public void dispose() {
        if (state == EngineState.STOPPED) {
            return;
        }

        LOG.info("Disposing Titanium Engine");
        state = EngineState.STOPPED;

        try {
            // Dispose subsystems in reverse order of initialization
            if (networkEngine != null) {
                networkEngine.dispose();
                LOG.debug("Network Engine disposed");
            }

            if (audioEngine != null) {
                audioEngine.dispose();
                LOG.debug("Audio Engine disposed");
            }

            if (renderingEngine != null) {
                renderingEngine.dispose();
                LOG.debug("Rendering Engine disposed");
            }

            if (physicsEngine != null) {
                physicsEngine.dispose();
                LOG.debug("Physics Engine disposed");
            }

            if (ecsManager != null) {
                ecsManager.dispose();
                LOG.debug("ECS Manager disposed");
            }

            if (aiEngine != null) {
                aiEngine.dispose();
                LOG.debug("AI Engine disposed");
            }

            LOG.info("Titanium Engine disposed successfully");

        } catch (Exception e) {
            LOG.error("Error during engine disposal", e);
        }
    }

    // Getters for subsystems

    /**
     * Get the ECS Manager
     *
     * @return the ECS Manager instance
     */
    public ECSManager getEcsManager() {
        return ecsManager;
    }

    /**
     * Get the Rendering Engine
     *
     * @return the Rendering Engine instance
     */
    public RenderingEngine getRenderingEngine() {
        return renderingEngine;
    }

    /**
     * Get the Physics Engine
     *
     * @return the Physics Engine instance
     */
    public PhysicsEngine getPhysicsEngine() {
        return physicsEngine;
    }

    /**
     * Get the Audio Engine
     *
     * @return the Audio Engine instance
     */
    public AudioEngine getAudioEngine() {
        return audioEngine;
    }

    /**
     * Get the Network Engine
     *
     * @return the Network Engine instance
     */
    public NetworkEngine getNetworkEngine() {
        return networkEngine;
    }

    /**
     * Get the AI Engine
     *
     * @return the AI Engine instance
     */
    public AIEngine getAIEngine() {
        return aiEngine;
    }

    /**
     * Get the current engine state
     *
     * @return the current EngineState
     */
    public EngineState getState() {
        return state;
    }

    /**
     * Get the engine configuration
     *
     * @return the Engine Configuration
     */
    public EngineConfiguration getConfiguration() {
        return configuration;
    }

    /**
     * Check if the engine is running
     *
     * @return true if the engine is in RUNNING state
     */
    public boolean isRunning() {
        return state == EngineState.RUNNING;
    }

    /**
     * Check if the engine is paused
     *
     * @return true if the engine is in PAUSED state
     */
    public boolean isPaused() {
        return state == EngineState.PAUSED;
    }

    /**
     * Check if the engine is initialized
     *
     * @return true if the engine has been initialized
     */
    public boolean isInitialized() {
        return state.ordinal() >= EngineState.INITIALIZED.ordinal();
    }

    /**
     * Create a headless application for server-side or testing use
     *
     * @param engine the engine instance
     * @param config the engine configuration
     * @return a HeadlessApplication
     */
    public static HeadlessApplication createHeadless(TitaniumEngine engine, EngineConfiguration config) {
        Preconditions.requireNotNull(engine, "Engine cannot be null");
        Preconditions.requireNotNull(config, "Configuration cannot be null");

        engine.initialize(config);
        return new HeadlessApplication(engine);
    }

    /**
     * Reset the singleton instance (primarily for testing)
     */
    public static synchronized void resetInstance() {
        if (instance != null) {
            if (instance.state == EngineState.RUNNING || instance.state == EngineState.PAUSED) {
                LOG.warn("Resetting instance while engine is still running");
                instance.dispose();
            }
            instance = null;
        }
    }
}
