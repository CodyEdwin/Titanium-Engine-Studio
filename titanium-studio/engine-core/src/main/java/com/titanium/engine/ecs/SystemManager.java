package com.titanium.engine.ecs;

import java.util.*;

/**
 * Manages ECS systems and their execution
 */
public class SystemManager {

    private final ECSManager ecsManager;
    private final Map<Class<? extends ECSSystem>, ECSSystem> systems = new HashMap<>();
    private final List<ECSSystem> sortedSystems = new ArrayList<>();

    public SystemManager(ECSManager ecsManager) {
        this.ecsManager = ecsManager;
    }

    /**
     * Add a system to the manager
     */
    @SuppressWarnings("unchecked")
    public <T extends ECSSystem> T addSystem(T system) {
        Class<? extends ECSSystem> systemClass = system.getClass();

        if (systems.containsKey(systemClass)) {
            throw new IllegalArgumentException("System already exists: " + systemClass.getName());
        }

        // Set the ECS manager reference
        system.setECSManager(ecsManager);

        systems.put(systemClass, system);
        updateSortedSystems();

        return system;
    }

    /**
     * Remove a system from the manager
     */
    public void removeSystem(Class<? extends ECSSystem> systemClass) {
        ECSSystem removed = systems.remove(systemClass);
        if (removed != null) {
            removed.setActive(false);
            updateSortedSystems();
        }
    }

    /**
     * Get a system by class
     */
    @SuppressWarnings("unchecked")
    public <T extends ECSSystem> T getSystem(Class<T> systemClass) {
        return (T) systems.get(systemClass);
    }

    /**
     * Update all active systems
     */
    void update(float deltaTime) {
        for (ECSSystem system : sortedSystems) {
            if (system.isActive()) {
                system.update(deltaTime);
            }
        }
    }

    /**
     * Sort systems by priority
     */
    private void updateSortedSystems() {
        sortedSystems.clear();
        sortedSystems.addAll(systems.values());
        sortedSystems.sort(Comparator.comparingInt(ECSSystem::getPriority));
    }

    /**
     * Get all registered systems
     */
    public Collection<ECSSystem> getAllSystems() {
        return Collections.unmodifiableCollection(systems.values());
    }
}
