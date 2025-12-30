package com.titanium.engine.ecs;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages components and their storage for entities
 * Uses data-oriented design for cache efficiency
 */
public class ComponentManager {

    // Component storage by type - optimized for iteration
    private final Map<Class<? extends Component>, ComponentStorage<?>> componentStorages =
        new ConcurrentHashMap<>();

    // Component type IDs for fast lookup
    private final Map<Class<? extends Component>, Integer> typeIds =
        new HashMap<>();
    private int nextTypeId = 0;

    /**
     * Add a component to an entity
     */
    @SuppressWarnings("unchecked")
    public <T extends Component> T addComponent(ECSManager.Entity entity, T component) {
        Class<T> componentClass = (Class<T>) component.getClass();

        // Get or create storage for this component type
        ComponentStorage<T> storage = getOrCreateStorage(componentClass);

        // Store component
        storage.set(entity.getId(), component);

        return component;
    }

    /**
     * Get a component from an entity
     */
    @SuppressWarnings("unchecked")
    public <T extends Component> T getComponent(ECSManager.Entity entity, Class<T> componentClass) {
        ComponentStorage<T> storage = getStorage(componentClass);
        if (storage == null) return null;

        return storage.get(entity.getId());
    }

    /**
     * Check if entity has a component
     */
    public boolean hasComponent(ECSManager.Entity entity, Class<? extends Component> componentClass) {
        ComponentStorage<?> storage = getStorage(componentClass);
        if (storage == null) return false;

        return storage.has(entity.getId());
    }

    /**
     * Remove a component from an entity
     */
    public void removeComponent(ECSManager.Entity entity, Class<? extends Component> componentClass) {
        ComponentStorage<?> storage = getStorage(componentClass);
        if (storage != null) {
            storage.remove(entity.getId());
        }
    }

    /**
     * Remove all components from an entity
     */
    public void removeAllComponents(ECSManager.Entity entity) {
        for (ComponentStorage<?> storage : componentStorages.values()) {
            storage.remove(entity.getId());
        }
    }

    /**
     * Get all components for an entity
     */
    @SuppressWarnings("unchecked")
    public List<Component> getAllComponents(ECSManager.Entity entity) {
        List<Component> components = new ArrayList<>();

        for (ComponentStorage<?> storage : componentStorages.values()) {
            Component component = (Component) storage.get(entity.getId());
            if (component != null) {
                components.add(component);
            }
        }

        return components;
    }

    /**
     * Get component storage, creating if necessary
     */
    @SuppressWarnings("unchecked")
    private <T extends Component> ComponentStorage<T> getOrCreateStorage(Class<T> componentClass) {
        return (ComponentStorage<T>) componentStorages.computeIfAbsent(
            componentClass,
            cls -> new ComponentStorage<>()
        );
    }

    /**
     * Get component storage if it exists
     */
    @SuppressWarnings("unchecked")
    private <T extends Component> ComponentStorage<T> getStorage(Class<T> componentClass) {
        return (ComponentStorage<T>) componentStorages.get(componentClass);
    }

    /**
     * Get component type ID
     */
    public int getTypeId(Class<? extends Component> componentClass) {
        return typeIds.computeIfAbsent(componentClass, cls -> nextTypeId++);
    }

    /**
     * Component storage - stores components in contiguous arrays for cache efficiency
     */
    private static class ComponentStorage<T extends Component> {
        private final Int2ObjectMap<T> components = new Int2ObjectMap<>();

        void set(int entityId, T component) {
            components.put(entityId, component);
        }

        T get(int entityId) {
            return components.get(entityId);
        }

        boolean has(int entityId) {
            return components.containsKey(entityId);
        }

        void remove(int entityId) {
            components.remove(entityId);
        }

        void clear() {
            components.clear();
        }

        Int2ObjectMap<T> getAll() {
            return components;
        }
    }

    /**
     * Simple int to object map implementation for component storage
     */
    private static class Int2ObjectMap<T> {
        private int[] keys = new int[16];
        private Object[] values = new Object[16];
        private int size = 0;

        void put(int key, T value) {
            // Check if key exists
            for (int i = 0; i < size; i++) {
                if (keys[i] == key) {
                    values[i] = value;
                    return;
                }
            }

            // Add new entry
            ensureCapacity(size + 1);
            keys[size] = key;
            values[size] = value;
            size++;
        }

        @SuppressWarnings("unchecked")
        T get(int key) {
            for (int i = 0; i < size; i++) {
                if (keys[i] == key) {
                    return (T) values[i];
                }
            }
            return null;
        }

        boolean containsKey(int key) {
            for (int i = 0; i < size; i++) {
                if (keys[i] == key) {
                    return true;
                }
            }
            return false;
        }

        void remove(int key) {
            for (int i = 0; i < size; i++) {
                if (keys[i] == key) {
                    // Remove by swapping with last element
                    keys[i] = keys[size - 1];
                    values[i] = values[size - 1];
                    values[size - 1] = null;
                    size--;
                    return;
                }
            }
        }

        void clear() {
            Arrays.fill(values, 0, size, null);
            size = 0;
        }

        private void ensureCapacity(int minCapacity) {
            if (minCapacity <= keys.length) return;

            int newCapacity = keys.length * 2;
            while (newCapacity < minCapacity) newCapacity *= 2;

            keys = Arrays.copyOf(keys, newCapacity);
            values = Arrays.copyOf(values, newCapacity);
        }
    }
}
