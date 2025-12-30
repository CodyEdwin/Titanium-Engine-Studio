package com.titanium.engine.rendering;

import com.badlogic.math.Matrix4;
import com.badlogic.math.Vector3;
import com.badlogic.math.MathUtils;

/**
 * Perspective camera implementation
 */
public class PerspectiveCamera extends Camera {

    private float fieldOfView;
    private float aspectRatio;

    public PerspectiveCamera(float fieldOfView, int width, int height) {
        this.fieldOfView = fieldOfView;
        this.aspectRatio = (float) width / height;
        updateProjection();
    }

    @Override
    public void update() {
        // Calculate view matrix
        view.setToLookAt(position, position.cpy().add(direction), up);
        combined.set(projection).mul(view);
    }

    @Override
    public Matrix4 getProjection() {
        return projection;
    }

    public void updateProjection() {
        projection.setToProjection(MathUtils.degRad * fieldOfView, aspectRatio, near, far);
    }

    public float getFieldOfView() {
        return fieldOfView;
    }

    public void setFieldOfView(float fieldOfView) {
        this.fieldOfView = fieldOfView;
        updateProjection();
    }

    public float getAspectRatio() {
        return aspectRatio;
    }

    public void setAspectRatio(float aspectRatio) {
        this.aspectRatio = aspectRatio;
        updateProjection();
    }

    public void resize(int width, int height) {
        aspectRatio = (float) width / height;
        updateProjection();
    }
}
