package com.titanium.engine.rendering;

import com.badlogic.graphics.g3d.ModelInstance;
import com.badlogic.math.Matrix4;
import com.badlogic.math.Vector3;

/**
 * Renderable object interface
 */
public interface Renderable {

    ModelInstance getModelInstance();

    boolean isVisible();

    void setVisible(boolean visible);

    Matrix4 getTransform();

    void setTransform(Matrix4 transform);

    Vector3 getPosition();

    void setPosition(float x, float y, float z);

    Vector3 getScale();

    void setScale(float x, float y, float z);

    default boolean isStatic() {
        return false;
    }
}
