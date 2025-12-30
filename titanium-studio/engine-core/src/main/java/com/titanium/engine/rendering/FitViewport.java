package com.titanium.engine.rendering;

import com.badlogic.gdx.Gdx;
import com.badlogic.math.Vector3;
import com.badlogic.math.Matrix4;

/**
 * Fit viewport that maintains aspect ratio while fitting to screen
 */
public class FitViewport extends Viewport {

    private final Vector3 tmp = new Vector3();

    public FitViewport(float worldWidth, float worldHeight, Camera camera) {
        super(worldWidth, worldHeight, camera);
    }

    @Override
    public void update(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;

        float aspect = worldWidth / worldHeight;
        float screenAspect = (float) screenWidth / screenHeight;

        float viewportWidth, viewportHeight;
        float viewportX, viewportY;

        if (screenAspect > aspect) {
            // Screen is wider than world - fit to height
            viewportHeight = screenHeight;
            viewportWidth = screenHeight * aspect;
            viewportX = (screenWidth - viewportWidth) / 2;
            viewportY = 0;
        } else {
            // Screen is taller than world - fit to width
            viewportWidth = screenWidth;
            viewportHeight = screenWidth / aspect;
            viewportX = 0;
            viewportY = (screenHeight - viewportHeight) / 2;
        }

        this.screenX = (int) viewportX;
        this.screenY = (int) viewportY;

        Gdx.gl.glViewport(screenX, screenY, (int) viewportWidth, (int) viewportHeight);
    }

    @Override
    public Vector3 unproject(Vector3 screenCoords) {
        float x = (screenCoords.x - screenX) / screenWidth * 2 - 1;
        float y = (screenCoords.y - screenY) / screenHeight * 2 - 1;

        Matrix4 inverse = camera.getCombined().inv();
        tmp.set(x, y, screenCoords.z).mul(inverse);

        return tmp;
    }

    @Override
    public Vector3 project(Vector3 worldCoords) {
        tmp.set(worldCoords).mul(camera.getCombined());

        float x = (tmp.x + 1) / 2 * screenWidth + screenX;
        float y = (tmp.y + 1) / 2 * screenHeight + screenY;
        float z = tmp.z;

        return new Vector3(x, y, z);
    }
}
