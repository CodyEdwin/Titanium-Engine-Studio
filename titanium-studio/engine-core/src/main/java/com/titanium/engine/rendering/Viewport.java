package com.titanium.engine.rendering;

import com.badlogic.math.Vector3;

/**
 * Viewport management for camera rendering
 */
public abstract class Viewport {

    protected float worldWidth;
    protected float worldHeight;
    protected Camera camera;
    protected int screenX, screenY, screenWidth, screenHeight;

    public Viewport(float worldWidth, float worldHeight, Camera camera) {
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.camera = camera;
    }

    public abstract void update(int screenWidth, int screenHeight);

    public abstract Vector3 unproject(Vector3 screenCoords);

    public abstract Vector3 project(Vector3 worldCoords);

    public float getWorldWidth() {
        return worldWidth;
    }

    public float getWorldHeight() {
        return worldHeight;
    }

    public Camera getCamera() {
        return camera;
    }

    public int getScreenX() {
        return screenX;
    }

    public int getScreenY() {
        return screenY;
    }

    public int getScreenWidth() {
        return screenWidth;
    }

    public int getScreenHeight() {
        return screenHeight;
    }
}
