package com.titanium.engine.physics;

import com.badlib.math.Matrix4;
import com.badlib.math.Vector3;
import com.badlogic.physics3d.Body;
import com.badlogic.physics3d.BodyType;

/**
 * Rigid body component for physics simulation
 */
public class RigidBody extends Body {

    public static final float DEFAULT_MASS = 1f;

    private float mass = DEFAULT_MASS;
    private BodyType bodyType = BodyType.DYNAMIC;
    private float friction = 0.5f;
    private float restitution = 0.3f;
    private boolean kinematic = false;

    private final Vector3 linearVelocity = new Vector3();
    private final Vector3 angularVelocity = new Vector3();

    public RigidBody() {
        super();
    }

    public RigidBody(float mass) {
        this.mass = mass;
        if (mass == 0) {
            this.bodyType = BodyType.STATIC;
        }
    }

    @Override
    public void setMassProperties(float mass, Vector3 centerOfMass, Vector3 inertia) {
        this.mass = mass;
        super.setMassProperties(mass, centerOfMass, inertia);
    }

    public float getMass() {
        return mass;
    }

    public void setMass(float mass) {
        this.mass = mass;
        updateBodyType();
    }

    public BodyType getBodyType() {
        return bodyType;
    }

    public void setBodyType(BodyType type) {
        this.bodyType = type;
        super.setBodyType(type);
    }

    public float getFriction() {
        return friction;
    }

    public void setFriction(float friction) {
        this.friction = friction;
        setFriction(friction);
    }

    public float getRestitution() {
        return restitution;
    }

    public void setRestitution(float restitution) {
        this.restitution = restitution;
        setRestitution(restitution);
    }

    public boolean isKinematic() {
        return kinematic;
    }

    public void setKinematic(boolean kinematic) {
        this.kinematic = kinematic;
        if (kinematic) {
            setBodyType(BodyType.KINEMATIC);
        } else {
            updateBodyType();
        }
    }

    public Vector3 getLinearVelocity(Vector3 out) {
        return out.set(linearVelocity);
    }

    public void setLinearVelocity(float x, float y, float z) {
        linearVelocity.set(x, y, z);
        setLinearVelocity(linearVelocity);
    }

    public Vector3 getAngularVelocity(Vector3 out) {
        return out.set(angularVelocity);
    }

    public void setAngularVelocity(float x, float y, float z) {
        angularVelocity.set(x, y, z);
        setAngularVelocity(angularVelocity);
    }

    public void applyForce(float x, float y, float z) {
        applyCentralForce(new Vector3(x, y, z));
    }

    public void applyImpulse(float x, float y, float z) {
        applyCentralImpulse(new Vector3(x, y, z));
    }

    public void applyTorque(float x, float y, float z) {
        applyTorque(new Vector3(x, y, z));
    }

    private void updateBodyType() {
        if (mass == 0) {
            setBodyType(BodyType.STATIC);
        } else if (kinematic) {
            setBodyType(BodyType.KINEMATIC);
        } else {
            setBodyType(BodyType.DYNAMIC);
        }
    }

    // Builder pattern
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final RigidBody body = new RigidBody();

        public Builder mass(float mass) {
            body.setMass(mass);
            return this;
        }

        public Builder kinematic(boolean kinematic) {
            body.setKinematic(kinematic);
            return this;
        }

        public Builder friction(float friction) {
            body.setFriction(friction);
            return this;
        }

        public Builder restitution(float restitution) {
            body.setRestitution(restitution);
            return this;
        }

        public RigidBody build() {
            return body;
        }
    }
}
