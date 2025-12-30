package com.titanium.engine.rendering;

import com.badlogic.math.Vector3;
import com.badlogic.math.Matrix4;

/**
 * Camera base class for rendering
 */
public abstract class Camera {

    protected final Vector3 position = new Vector3();
    protected final Vector3 direction = new Vector3(0, 0, -1);
    protected final Vector3 up = new Vector3(0, 1, 0);
    protected final Vector3 right = new Vector3(1, 0, 0);

    protected final Matrix4 view = new Matrix4();
    protected final Matrix4 projection = new Matrix4();
    protected final Matrix4 combined = new Matrix4();

    protected float near = 0.1f;
    protected float far = 1000f;

    public abstract void update();

    public abstract Matrix4 getProjection();

    public Vector3 getPosition() {
        return position;
    }

    public Vector3 getDirection() {
        return direction;
    }

    public Vector3 getUp() {
        return up;
    }

    public Vector3 getRight() {
        return right;
    }

    public Matrix4 getView() {
        return view;
    }

    public Matrix4 getCombined() {
        return combined;
    }

    public float getNear() {
        return near;
    }

    public float getFar() {
        return far;
    }

    public void setNear(float near) {
        this.near = near;
    }

    public void setFar(float far) {
        this.far = far;
    }

    /**
     * Look at a target point
     */
    public void lookAt(float x, float y, float z) {
        lookAt(new Vector3(x, y, z));
    }

    /**
     * Look at a target point
     */
    public void lookAt(Vector3 target) {
        direction.set(target).sub(position).nor();
        right.set(direction).crs(up).nor();
        up.set(right).crs(direction).nor();
    }

    /**
     * Rotate around an axis
     */
    public void rotate(Vector3 axis, float angle) {
        direction.rotate(axis, angle);
        up.rotate(axis, angle);
        right.rotate(axis, angle);
    }
}
