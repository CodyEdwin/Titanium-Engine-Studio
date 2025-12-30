package com.titanium.engine.physics;

import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.RayCastCallback;
import com.titanium.engine.ecs.ECSManager;
import com.titanium.engine.ecs.Component;
import com.titanium.engine.ecs.ECSSystem;

/**
 * Physics Engine - Manages physics simulation using Box2D
 *
 * Provides:
 * - Rigid body dynamics
 * - Collision detection and response
 * - Joint systems (revolute, prismatic, distance, etc.)
 * - Ray casting
 * - Trigger volumes
 *
 * Note: For 3D physics with Bullet Physics, use the gdx-bullet extension
 * This implementation uses Box2D which is the default LibGDX physics system
 */
public class PhysicsEngine {

    private PhysicsConfiguration config;
    private World world;
    private final PhysicsSystem physicsSystem;

    public PhysicsEngine() {
        this.physicsSystem = new PhysicsSystem();
    }

    public void initialize(PhysicsConfiguration config) {
        this.config = config;

        // Create world with gravity
        Vector3 gravity = new Vector3(0, config.gravity, 0);
        this.world = new World(gravity);

        // Configure collision detection
        world.setContactListener(null);
    }

    public void create() {
        // Register physics system with ECS
    }

    public void update(float deltaTime) {
        // Step physics simulation
        world.step(deltaTime, config.velocityIterations, config.positionIterations);
    }

    public void dispose() {
        world.dispose();
    }

    // Public API
    public World getWorld() {
        return world;
    }

    public void addRigidBody(RigidBody body) {
        world.createBody(body.getLibGDXBody());
    }

    public void removeRigidBody(RigidBody body) {
        world.destroyBody(body.getLibGDXBody());
    }

    public void raycast(Vector3 start, Vector3 end, RayCastCallback callback) {
        world.rayCast(start, end, callback);
    }

    public PhysicsSystem getPhysicsSystem() {
        return physicsSystem;
    }

    /**
     * Physics configuration
     */
    public static class PhysicsConfiguration {
        public float gravity = -9.81f;
        public int velocityIterations = 6;
        public int positionIterations = 2;
        public boolean allowSleep = true;
        public boolean warmStarting = true;
        public boolean continuousCollision = true;
    }

    /**
     * Raycast result container
     */
    public static class RaycastResult {
        private final boolean hit;
        private final Vector3 hitPoint;
        private final Vector3 hitNormal;
        private final float fraction;

        public RaycastResult(boolean hit, Vector3 hitPoint, Vector3 hitNormal, float fraction) {
            this.hit = hit;
            this.hitPoint = hitPoint;
            this.hitNormal = hitNormal;
            this.fraction = fraction;
        }

        public boolean isHit() { return hit; }
        public Vector3 getHitPoint() { return hitPoint; }
        public Vector3 getHitNormal() { return hitNormal; }
        public float getFraction() { return fraction; }
    }
}
