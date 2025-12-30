package com.titanium.engine.physics;

import com.badlogic.physics3d.World;
import com.badlib.math.Vector3;
import com.titanium.engine.ecs.ECSManager;
import com.titanium.engine.ecs.Component;
import com.titanium.engine.ecs.ECSSystem;

/**
 * Physics Engine - Manages physics simulation using Bullet Physics
 *
 * Provides:
 * - Rigid body dynamics
 * - Collision detection and response
 * - Soft body simulation (cloth, ropes)
 * - Ragdoll systems
 * - Vehicle physics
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

        // Create Bullet world with gravity
        Vector3 gravity = new Vector3(0, config.gravity, 0);
        this.world = new World(gravity);

        // Configure collision detection
        world.setContactIteratorFilter(null);
    }

    public void create() {
        // Register physics system with ECS
    }

    public void update(float deltaTime) {
        // Step physics simulation
        world.stepSimulation(deltaTime, config.maxSubSteps, config.fixedTimeStep);
    }

    public void dispose() {
        world.dispose();
    }

    // Public API
    public World getWorld() {
        return world;
    }

    public void addRigidBody(RigidBody body) {
        world.addRigidBody(body.getLibGDXBody());
    }

    public void removeRigidBody(RigidBody body) {
        world.removeRigidBody(body.getLibGDXBody());
    }

    public void addSoftBody(SoftBody body) {
        world.addSoftBody(body.getLibGDXSoftBody());
    }

    public void addCollisionObject(CollisionObject object) {
        world.addCollisionObject(object.getLibGDXObject());
    }

    public RaycastResult raycast(Vector3 start, Vector3 end) {
        return new RaycastResult(world.raycast(start, end));
    }

    public PhysicsSystem getPhysicsSystem() {
        return physicsSystem;
    }

    /**
     * Physics configuration
     */
    public static class PhysicsConfiguration {
        public float gravity = -9.81f;
        public int maxSubSteps = 6;
        public float fixedTimeStep = 1f / 60f;
        public boolean softBodySupport = false;
        public boolean vehicleSupport = true;
        public boolean debugDraw = false;
    }

    /**
     * Raycast result container
     */
    public static class RaycastResult {
        private final boolean hit;
        private final Vector3 hitPoint;
        private final Vector3 hitNormal;
        private final CollisionObject collisionObject;

        public RaycastResult(boolean hit, Vector3 hitPoint, Vector3 hitNormal, CollisionObject object) {
            this.hit = hit;
            this.hitPoint = hitPoint;
            this.hitNormal = hitNormal;
            this.collisionObject = object;
        }

        public boolean isHit() { return hit; }
        public Vector3 getHitPoint() { return hitPoint; }
        public Vector3 getHitNormal() { return hitNormal; }
        public CollisionObject getCollisionObject() { return collisionObject; }
    }
}
