package com.titanium.engine.ecs;

import java.util.*;
import java.util.function.*;

/**
 * Query class for finding entities matching component criteria
 * Supports efficient iteration and filtering
 */
public class EntityQuery {

    private final ECSManager ecsManager;
    private final Set<Class<? extends Component>> requiredComponents = new HashSet<>();
    private final Set<Class<? extends Component>> excludedComponents = new HashSet<>();
    private final List<Predicate<ECSManager.Entity>> customFilters = new ArrayList<>();

    public EntityQuery(ECSManager ecsManager, Class<? extends Component>... componentTypes) {
        this.ecsManager = ecsManager;
        for (Class<? extends Component> type : componentTypes) {
            this.requiredComponents.add(type);
        }
    }

    /**
     * Add a required component type
     */
    public EntityQuery with(Class<? extends Component> componentClass) {
        requiredComponents.add(componentClass);
        return this;
    }

    /**
     * Add an excluded component type
     */
    public EntityQuery without(Class<? extends Component> componentClass) {
        excludedComponents.add(componentClass);
        return this;
    }

    /**
     * Add a custom filter predicate
     */
    public EntityQuery filter(Predicate<ECSManager.Entity> filter) {
        customFilters.add(filter);
        return this;
    }

    /**
     * Get all matching entities
     */
    public List<ECSManager.Entity> getEntities() {
        List<ECSManager.Entity> result = new ArrayList<>();

        for (ECSManager.Entity entity : ecsManager.getEntityManager().getAllEntities()) {
            if (!entity.isActive()) continue;

            if (!matches(entity)) continue;

            result.add(entity);
        }

        return result;
    }

    /**
     * Get first matching entity or null
     */
    public ECSManager.Entity getFirst() {
        for (ECSManager.Entity entity : ecsManager.getEntityManager().getAllEntities()) {
            if (!entity.isActive()) continue;

            if (matches(entity)) {
                return entity;
            }
        }

        return null;
    }

    /**
     * Get count of matching entities
     */
    public int getCount() {
        int count = 0;

        for (ECSManager.Entity entity : ecsManager.getEntityManager().getAllEntities()) {
            if (!entity.isActive()) continue;

            if (matches(entity)) {
                count++;
            }
        }

        return count;
    }

    /**
     * Check if entity matches query criteria
     */
    private boolean matches(ECSManager.Entity entity) {
        // Check required components
        for (Class<? extends Component> componentClass : requiredComponents) {
            if (!entity.hasComponent(componentClass)) {
                return false;
            }
        }

        // Check excluded components
        for (Class<? extends Component> componentClass : excludedComponents) {
            if (entity.hasComponent(componentClass)) {
                return false;
            }
        }

        // Check custom filters
        for (Predicate<ECSManager.Entity> filter : customFilters) {
            if (!filter.test(entity)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Iterate over matching entities
     */
    public void forEach(Consumer<? super ECSManager.Entity> action) {
        for (ECSManager.Entity entity : getEntities()) {
            action.accept(entity);
        }
    }

    /**
     * Stream matching entities
     */
    public java.util.stream.Stream<ECSManager.Entity> stream() {
        return getEntities().stream();
    }
}
