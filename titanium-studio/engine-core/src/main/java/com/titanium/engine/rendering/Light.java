package com.titanium.engine.rendering;

import com.badlogic.math.Vector3;
import com.badlogic.graphics.g3d.RenderableProvider;
import com.badlogic.graphics.g3d.Renderable;

/**
 * Light source for rendering
 */
public class Light implements RenderableProvider {

    public enum LightType {
        POINT,
        DIRECTIONAL,
        SPOT
    }

    public LightType type = LightType.POINT;
    public Vector3 position = new Vector3();
    public Vector3 direction = new Vector3(0, -1, 0);
    public Vector3 color = new Vector3(1, 1, 1);
    public float intensity = 1.0f;

    // Attenuation for point/spot lights
    public float constant = 1.0f;
    public float linear = 0.1f;
    public float quadratic = 0.01f;

    // Spot light properties
    public float spotAngle = 30f;
    public float spotExponent = 1.0f;

    // Shadow properties
    public boolean castShadows = false;
    public float shadowMapSize = 1024;
    public float shadowDistance = 50f;
    public int shadowCascades = 1;

    public Light() {}

    public Light(LightType type, Vector3 position, Vector3 color, float intensity) {
        this.type = type;
        this.position.set(position);
        this.color.set(color);
        this.intensity = intensity;
    }

    public static Light point(Vector3 position, Vector3 color, float intensity) {
        return new Light(LightType.POINT, position, color, intensity);
    }

    public static Light directional(Vector3 direction, Vector3 color, float intensity) {
        Light light = new Light(LightType.DIRECTIONAL, new Vector3(), color, intensity);
        light.direction.set(direction);
        return light;
    }

    public static Light spot(Vector3 position, Vector3 direction, Vector3 color, float intensity) {
        Light light = new Light(LightType.SPOT, position, color, intensity);
        light.direction.set(direction);
        return light;
    }

    @Override
    public void getRenderables(Array<Renderable> renderables, Array<Renderable> buckets) {
        // Lights don't have geometry to render
    }

    // Builder pattern methods
    public Light withColor(float r, float g, float b) {
        color.set(r, g, b);
        return this;
    }

    public Light withIntensity(float intensity) {
        this.intensity = intensity;
        return this;
    }

    public Light withShadows(boolean cast, float distance) {
        this.castShadows = cast;
        this.shadowDistance = distance;
        return this;
    }
}
