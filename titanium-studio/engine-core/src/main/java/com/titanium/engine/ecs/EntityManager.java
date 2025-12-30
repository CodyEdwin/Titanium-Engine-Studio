package com.titanium.engine.ecs;

import java.util.*;

/**
 * Manages entity creation, destruction, and identity
 */
public class EntityManager {

    private final BitSet availableIds = new BitSet();
    private final Map<Integer, ECSManager.Entity> entities = new HashMap<>();
    private int nextId = 0;
    private int entityCount = 0;

    public EntityManager() {
        // Pre-allocate some entity IDs
        for (int i = 0; i < 100; i++) {
            availableIds.set(i);
        }
        nextId = 100;
    }

    ECSManager.Entity createEntity() {
        int id = findAvailableId();
        availableIds.clear(id);

        ECSManager.Entity entity = new ECSManager.Entity(id, null);
        entities.put(id, entity);
        entityCount++;

        return entity;
    }

    void destroyEntity(ECSManager.Entity entity) {
        if (entity == null) return;

        int id = entity.getId();
        entities.remove(id);
        availableIds.set(id);
        entityCount--;

        entity.setActive(false);
    }

    ECSManager.Entity getEntity(int entityId) {
        return entities.get(entityId);
    }

    int getEntityCount() {
        return entityCount;
    }

    private int findAvailableId() {
        // Find first available ID
        int id = availableIds.nextSetBit(0);
        if (id < 0) {
            // No pre-allocated IDs available, create new one
            id = nextId++;
        }
        return id;
    }

    Collection<ECSManager.Entity> getAllEntities() {
        return Collections.unmodifiableCollection(entities.values());
    }
}
