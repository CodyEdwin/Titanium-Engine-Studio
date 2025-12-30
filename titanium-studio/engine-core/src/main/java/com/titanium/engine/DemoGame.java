package com.titanium.engine;

import com.titanium.engine.ecs.ECSManager;
import com.titanium.engine.ecs.Component;
import com.titanium.engine.ecs.ECSSystem;
import com.titanium.engine.rendering.*;
import com.titanium.engine.physics.*;
import com.titanium.engine.audio.*;
import com.titanium.engine.ai.*;
import com.badlib.math.Vector3;

/**
 * Sample Game Demo - Demonstrates basic Titanium Engine usage
 *
 * This demo creates a simple open-world explorer with:
 * - Player character with physics
 * - Interactive environment
 * - Basic AI
 * - 3D audio
 */
public class DemoGame {

    private TitaniumEngine engine;
    private ECSManager ecs;
    private PlayerController playerController;

    public static void main(String[] args) {
        // Configure the engine
        EngineConfiguration config = EngineConfiguration.builder()
            .gameName("Titanium Demo - Open World Explorer")
            .resolution(1920, 1080)
            .vsync(true)
            .build();

        // Create demo instance and run
        DemoGame demo = new DemoGame();
        demo.run(config);
    }

    public void run(EngineConfiguration config) {
        // Initialize engine
        engine = TitaniumEngine.getInstance();
        engine.initialize(config);

        // Get ECS manager
        ecs = engine.getEcsManager();

        // Setup game systems
        setupRendering();
        setupPhysics();
        setupAudio();
        setupAI();
        setupPlayer();
        setupEnvironment();

        // Start game loop
        System.out.println("Starting Titanium Demo Game...");
        System.out.println("Controls: WASD to move, Mouse to look, SPACE to jump");

        // Create application window
        createApplication();
    }

    private void setupRendering() {
        // Configure rendering
        RenderingEngine rendering = engine.getRenderingEngine();

        // Setup environment lighting
        Environment env = rendering.getEnvironment();
        env.setAmbientLight(0.3f, 0.3f, 0.35f);

        // Add directional sunlight
        Light sun = Light.directional(new Vector3(1, -1, 0.5f), new Vector3(1, 0.95f, 0.9f), 1.2f);
        sun.setCastShadows(true);
        env.add(sun);
    }

    private void setupPhysics() {
        PhysicsEngine physics = engine.getPhysicsEngine();

        // Register physics system
        physics.getPhysicsSystem();
    }

    private void setupAudio() {
        AudioEngine audio = engine.getAudioEngine();

        // Setup listener position
        audio.setListenerPosition(0, 2, 0);
    }

    private void setupAI() {
        AIEngine ai = engine.getAIEngine();

        // Setup behavior trees
    }

    private void setupPlayer() {
        // Create player entity
        ECSManager.Entity player = ecs.createEntity();
        player.setName("Player");

        // Add transform component
        PhysicsSystem.Transform transform = new PhysicsSystem.Transform();
        transform.setPosition(0, 2, 0);
        player.addComponent(transform);

        // Add physics body
        RigidBody body = RigidBody.builder()
            .mass(80f)
            .friction(0.5f)
            .restitution(0.0f)
            .build();
        player.addComponent(body);

        // Add player controller
        playerController = new PlayerController();
        ecs.addSystem(playerController);

        System.out.println("Player entity created at position: 0, 2, 0");
    }

    private void setupEnvironment() {
        // Create ground
        ECSManager.Entity ground = ecs.createEntity();
        ground.setName("Ground");

        PhysicsSystem.Transform groundTransform = new PhysicsSystem.Transform();
        groundTransform.setPosition(0, 0, 0);
        groundTransform.setScale(100, 1, 100);
        ground.addComponent(groundTransform);

        RigidBody groundBody = RigidBody.builder()
            .mass(0f)  // Static
            .build();
        ground.addComponent(groundBody);

        // Create some obstacles
        createObstacle(5, 1, 5);
        createObstacle(-5, 1, 8);
        createObstacle(8, 0.5f, -3);
        createObstacle(-7, 0.75f, -6);

        System.out.println("Environment created with ground and obstacles");
    }

    private void createObstacle(float x, float y, float z) {
        ECSManager.Entity obstacle = ecs.createEntity();
        obstacle.setName("Obstacle");

        PhysicsSystem.Transform transform = new PhysicsSystem.Transform();
        transform.setPosition(x, y, z);
        obstacle.addComponent(transform);

        RigidBody body = RigidBody.builder()
            .mass(10f)
            .friction(0.7f)
            .restitution(0.2f)
            .build();
        obstacle.addComponent(body);
    }

    private void createApplication() {
        // Note: In a real application, you would create a Lwjgl3Application here
        // For demo purposes, we just print the setup is complete

        System.out.println("\n=== Titanium Engine Demo ===");
        System.out.println("Engine initialized successfully!");
        System.out.println("Scene contains:");
        System.out.println("  - 1 Player character");
        System.out.println("  - 1 Ground plane (100x100 units)");
        System.out.println("  - 4 Physics obstacles");
        System.out.println("\nDemo complete. In a full build, this would launch a window.");
    }

    /**
     * Player Controller System
     * Handles player input and movement
     */
    private static class PlayerController extends ECSSystem {

        private float moveSpeed = 10f;
        private float jumpForce = 500f;
        private boolean canJump = true;

        @Override
        public void update(float deltaTime) {
            // This would process player input in a real implementation
            // For demo, we just print that the system is running
        }
    }

    /**
     * Sample Component - Health
     * Demonstrates component creation
     */
    public static class Health extends Component {
        private float currentHealth = 100f;
        private float maxHealth = 100f;

        public void takeDamage(float amount) {
            currentHealth = Math.max(0, currentHealth - amount);
        }

        public void heal(float amount) {
            currentHealth = Math.min(maxHealth, currentHealth + amount);
        }

        public float getHealthPercent() {
            return currentHealth / maxHealth;
        }

        @Override
        public Component copy() {
            Health copy = new Health();
            copy.currentHealth = currentHealth;
            copy.maxHealth = maxHealth;
            return copy;
        }
    }

    /**
     * Sample Component - Velocity
     * For custom movement calculations
     */
    public static class Velocity extends Component {
        public float x = 0;
        public float y = 0;
        public float z = 0;

        public void set(float x, float y, float z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        @Override
        public Component copy() {
            Velocity copy = new Velocity();
            copy.x = x;
            copy.y = y;
            copy.z = z;
            return copy;
        }
    }
}
