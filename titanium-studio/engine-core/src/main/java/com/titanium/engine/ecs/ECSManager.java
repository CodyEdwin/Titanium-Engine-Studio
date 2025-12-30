package com.titanium.engine.ecs;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

/**
 * Entity Component System (ECS) Manager
 *
 * A high-performance ECS implementation inspired by Ashley and Artemis-odb.
 * Optimized for processing thousands of entities with efficient memory usage
 * and support for parallel system execution.
 */
public class ECSManager {

    private final EntityManager entityManager;
    private final SystemManager systemManager;
    private final ComponentManager componentManager;

    private final ExecutorService systemExecutor;
    private boolean running = false;

    public ECSManager() {
        this.entityManager = new EntityManager();
        this.systemManager = new SystemManager(this);
        this.componentManager = new ComponentManager();

        // Create thread pool for parallel system execution
        this.systemExecutor = Executors.newFixedThreadPool(
            Math.max(1, Runtime.getRuntime().availableProcessors() - 1)
        );
    }

    public void initialize() {
        // Initialize any required resources
    }

    public void create() {
        running = true;
    }

    /**
     * Update all systems with the given delta time
     */
    public void update(float deltaTime) {
        if (!running) return;

        systemManager.update(deltaTime);
    }

    public void dispose() {
        running = false;
        systemExecutor.shutdown();
        try {
            if (!systemExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                systemExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            systemExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    // Entity operations
    public Entity createEntity() {
        return entityManager.createEntity();
    }

    public void destroyEntity(Entity entity) {
        entityManager.destroyEntity(entity);
        componentManager.removeAllComponents(entity);
    }

    public void destroyEntity(int entityId) {
        destroyEntity(entityManager.getEntity(entityId));
    }

    // Component operations
    public <T extends Component> T addComponent(Entity entity, T component) {
        return componentManager.addComponent(entity, component);
    }

    public <T extends Component> T getComponent(Entity entity, Class<T> componentClass) {
        return componentManager.getComponent(entity, componentClass);
    }

    public boolean hasComponent(Entity entity, Class<? extends Component> componentClass) {
        return componentManager.hasComponent(entity, componentClass);
    }

    public void removeComponent(Entity entity, Class<? extends Component> componentClass) {
        componentManager.removeComponent(entity, componentClass);
    }

    // System operations
    public <T extends ECSSystem> T addSystem(T system) {
        return systemManager.addSystem(system);
    }

    public void removeSystem(Class<? extends ECSSystem> systemClass) {
        systemManager.removeSystem(systemClass);
    }

    public <T extends ECSSystem> T getSystem(Class<T> systemClass) {
        return systemManager.getSystem(systemClass);
    }

    // Query operations
    public EntityQuery query(ComponentType... componentTypes) {
        return new EntityQuery(this, componentTypes);
    }

    public EntityQuery queryAll() {
        return new EntityQuery(this);
    }

    // Internal managers access
    EntityManager getEntityManager() { return entityManager; }
    SystemManager getSystemManager() { return systemManager; }
    ComponentManager getComponentManager() { return componentManager; }
    ExecutorService getSystemExecutor() { return systemExecutor; }

    /**
     * Entity class representing a game object
     */
    public static class Entity {
        private final int id;
        private final ECSManager manager;
        private boolean active = true;
        private String name = "";

        Entity(int id, ECSManager manager) {
            this.id = id;
            this.manager = manager;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public boolean isActive() { return active; }
        public void setActive(boolean active) { this.active = active; }

        public <T extends Component> T addComponent(T component) {
            return manager.addComponent(this, component);
        }

        public <T extends Component> T getComponent(Class<T> componentClass) {
            return manager.getComponent(this, componentClass);
        }

        public boolean hasComponent(Class<? extends Component> componentClass) {
            return manager.hasComponent(this, componentClass);
        }

        public void removeComponent(Class<? extends Component> componentClass) {
            manager.removeComponent(this, componentClass);
        }

        public void destroy() {
            manager.destroyEntity(this);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Entity entity = (Entity) o;
            return id == entity.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }
}
