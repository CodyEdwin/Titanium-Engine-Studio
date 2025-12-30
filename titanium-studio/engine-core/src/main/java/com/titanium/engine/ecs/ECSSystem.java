package com.titanium.engine.ecs;

/**
 * Base class for all ECS systems
 * Systems contain logic that operates on entities with specific component combinations
 */
public abstract class ECSSystem {

    private ECSManager ecsManager;
    private boolean active = true;
    private int priority = 0;

    /**
     * Set the ECS manager reference
     */
    void setECSManager(ECSManager ecsManager) {
        this.ecsManager = ecsManager;
    }

    /**
     * Get the ECS manager
     */
    protected ECSManager getECSManager() {
        return ecsManager;
    }

    /**
     * Update the system
     * @param deltaTime Time since last frame in seconds
     */
    public abstract void update(float deltaTime);

    /**
     * Check if system is active
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Set system active state
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Get system priority (lower = runs first)
     */
    public int getPriority() {
        return priority;
    }

    /**
     * Set system priority
     */
    public void setPriority(int priority) {
        this.priority = priority;
    }

    /**
     * Called when system is added to the manager
     */
    public void onAdded() {}

    /**
     * Called when system is removed from the manager
     */
    public void onRemoved() {}
}
