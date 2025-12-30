package com.titanium.engine.rendering;

import com.badlogic.graphics.g3d.*;
import com.badlogic.math.Matrix4;

/**
 * Simple model batch for rendering
 * Wraps LibGDX's ModelBatch for compatibility
 */
public class ModelBatch {

    private final com.badlogic.graphics.g3d.ModelBatch libgdxBatch;

    public ModelBatch() {
        this.libgdxBatch = new com.badlogic.graphics.g3d.ModelBatch();
    }

    public void render(Renderable renderable, Environment environment) {
        if (renderable == null || !renderable.isVisible()) return;

        libgdxBatch.begin(environment.getMainCamera());
        libgdxBatch.render(renderable.getModelInstance(), environment);
        libgdxBatch.end();
    }

    public void render(Iterable<Renderable> renderables, Environment environment) {
        if (renderables == null) return;

        libgdxBatch.begin(environment.getMainCamera());
        for (Renderable renderable : renderables) {
            if (renderable.isVisible()) {
                libgdxBatch.render(renderable.getModelInstance(), environment);
            }
        }
        libgdxBatch.end();
    }

    public void dispose() {
        libgdxBatch.dispose();
    }
}
