package com.titanium.engine.rendering;

import com.badlogic.math.Vector3;
import java.util.*;

/**
 * Rendering environment containing lights and ambient settings
 */
public class Environment {

    private final Vector3 ambientLight = new Vector3(0.2f, 0.2f, 0.2f);
    private final List<Light> lights = new ArrayList<>();

    public void clearLights() {
        lights.clear();
    }

    public void add(Light light) {
        lights.add(light);
    }

    public void remove(Light light) {
        lights.remove(light);
    }

    public Vector3 getAmbientLight() {
        return ambientLight;
    }

    public void setAmbientLight(float r, float g, float b) {
        ambientLight.set(r, g, b);
    }

    public List<Light> getLights() {
        return lights;
    }

    public Light getDirectionalLight() {
        for (Light light : lights) {
            if (light.type == Light.LightType.DIRECTIONAL) {
                return light;
            }
        }
        return null;
    }
}
