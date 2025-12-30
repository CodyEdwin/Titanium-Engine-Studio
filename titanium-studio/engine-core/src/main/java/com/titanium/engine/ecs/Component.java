package com.titanium.engine.ecs;

/**
 * Base class for all ECS components
 * Components are data containers with no logic
 */
public abstract class Component {

    /**
     * Called when component is attached to an entity
     */
    public void onAttach(ECSManager.Entity entity) {}

    /**
     * Called when component is removed from an entity
     */
    public void onDetach(ECSManager.Entity entity) {}

    /**
     * Create a copy of this component
     */
    public abstract Component copy();
}
