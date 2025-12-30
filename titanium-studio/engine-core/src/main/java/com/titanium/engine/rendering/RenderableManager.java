package com.titanium.engine.rendering;

import com.badlogic.graphics.g3d.ModelInstance;
import com.badlogic.math.Matrix4;
import java.util.*;

/**
 * Manages all renderable objects in the scene
 */
public class RenderableManager {

    private final List<Renderable> renderables = new ArrayList<>();
    private final List<Light> lights = new ArrayList<>();

    public void initialize() {}

    public void add(Renderable renderable) {
        if (renderable == null) return;
        renderables.add(renderable);

        if (renderable instanceof Light) {
            lights.add((Light) renderable);
        }
    }

    public void remove(Renderable renderable) {
        renderables.remove(renderable);
        if (renderable instanceof Light) {
            lights.remove(renderable);
        }
    }

    public void render(ModelBatch batch, Camera camera, Environment environment) {
        // Add lights to environment
        environment.clearLights();
        for (Light light : lights) {
            environment.add(light);
        }

        // Sort and render all renderables
        for (Renderable renderable : renderables) {
            if (renderable.isVisible()) {
                batch.render(renderable.getModelInstance(), environment);
            }
        }
    }

    public void dispose() {
        renderables.clear();
        lights.clear();
    }

    public int getRenderableCount() {
        return renderables.size();
    }
}
