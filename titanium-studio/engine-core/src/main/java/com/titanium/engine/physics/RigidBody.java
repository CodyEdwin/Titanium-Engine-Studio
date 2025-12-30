package com.titanium.engine.physics;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.EdgeShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.ChainShape;
import com.badlogic.gdx.physics.box2d.RevoluteJointDef;
import com.badlogic.gdx.physics.box2d.DistanceJointDef;
import com.badlogic.gdx.physics.box2d.PrismaticJointDef;
import com.badlogic.gdx.physics.box2d.Joint;

/**
 * Rigid body wrapper for physics simulation
 * Wraps LibGDX Box2D body with enhanced functionality
 */
public class RigidBody {

    public enum BodyType {
        STATIC,
        KINEMATIC,
        DYNAMIC
    }

    public static final float DEFAULT_MASS = 1f;

    private final Body libGDXBody;
    private float mass = DEFAULT_MASS;
    private BodyType bodyType = BodyType.DYNAMIC;
    private float friction = 0.5f;
    private float restitution = 0.3f;
    private boolean active = true;

    // Constructors
    public RigidBody(Body libGDXBody) {
        this.libGDXBody = libGDXBody;
    }

    public RigidBody(float x, float y, BodyType type) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.position.set(x, y);
        switch (type) {
            case STATIC:
                bodyDef.type = BodyDef.BodyType.StaticBody;
                break;
            case KINEMATIC:
                bodyDef.type = BodyDef.BodyType.KinematicBody;
                break;
            case DYNAMIC:
            default:
                bodyDef.type = BodyDef.BodyType.DynamicBody;
                break;
        }
        this.libGDXBody = new Body(bodyDef, null, 0f);
        this.bodyType = type;
    }

    // Position and rotation
    public void setPosition(float x, float y) {
        libGDXBody.setTransform(x, y, libGDXBody.getAngle());
    }

    public void setPosition(Vector2 position) {
        libGDXBody.setTransform(position.x, position.y, libGDXBody.getAngle());
    }

    public Vector2 getPosition() {
        return libGDXBody.getPosition();
    }

    public void setAngle(float angle) {
        libGDXBody.setTransform(libGDXBody.getPosition().x, libGDXBody.getPosition().y, angle);
    }

    public float getAngle() {
        return libGDXBody.getAngle();
    }

    public void setRotation(float degrees) {
        setAngle((float) Math.toRadians(degrees));
    }

    // Scale
    public void setScale(float scaleX, float scaleY) {
        // Note: Box2D bodies don't support scaling directly
        // This would need to recreate fixtures with new shapes
    }

    // Body type
    public BodyType getBodyType() {
        return bodyType;
    }

    public void setBodyType(BodyType type) {
        this.bodyType = type;
        BodyDef.BodyType libGDXType;
        switch (type) {
            case STATIC:
                libGDXType = BodyDef.BodyType.StaticBody;
                break;
            case KINEMATIC:
                libGDXType = BodyDef.BodyType.KinematicBody;
                break;
            case DYNAMIC:
            default:
                libGDXType = BodyDef.BodyType.DynamicBody;
                break;
        }
        libGDXBody.setType(libGDXType);
    }

    // Mass properties
    public float getMass() {
        return mass;
    }

    public void setMass(float mass) {
        this.mass = mass;
        if (bodyType == BodyType.DYNAMIC) {
            libGDXBody.resetMassData();
        }
    }

    public float getInertia() {
        return libGDXBody.getInertia();
    }

    public void setInertia(float inertia) {
        libGDXBody.setInertia(inertia);
    }

    public void resetMassData() {
        libGDXBody.resetMassData();
    }

    // Material properties
    public float getFriction() {
        return friction;
    }

    public void setFriction(float friction) {
        this.friction = friction;
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            fixture.setFriction(friction);
        }
    }

    public float getRestitution() {
        return restitution;
    }

    public void setRestitution(float restitution) {
        this.restitution = restitution;
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            fixture.setRestitution(restitution);
        }
    }

    public float getDensity() {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            return fixture.getDensity();
        }
        return 0f;
    }

    public void setDensity(float density) {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            fixture.setDensity(density);
        }
        if (bodyType == BodyType.DYNAMIC) {
            libGDXBody.resetMassData();
        }
    }

    // Velocity
    public Vector2 getLinearVelocity() {
        return libGDXBody.getLinearVelocity();
    }

    public void setLinearVelocity(Vector2 velocity) {
        libGDXBody.setLinearVelocity(velocity);
    }

    public void setLinearVelocity(float x, float y) {
        libGDXBody.setLinearVelocity(x, y);
    }

    public float getLinearVelocityX() {
        return libGDXBody.getLinearVelocity().x;
    }

    public float getLinearVelocityY() {
        return libGDXBody.getLinearVelocity().y;
    }

    public float getAngularVelocity() {
        return libGDXBody.getAngularVelocity();
    }

    public void setAngularVelocity(float angularVelocity) {
        libGDXBody.setAngularVelocity(angularVelocity);
    }

    // Forces
    public void applyForce(Vector2 force, Vector2 point) {
        libGDXBody.applyForce(force, point, true);
    }

    public void applyForceToCenter(Vector2 force) {
        libGDXBody.applyForceToCenter(force, true);
    }

    public void applyForce(float fx, float fy) {
        libGDXBody.applyForceToCenter(new Vector2(fx, fy), true);
    }

    public void applyLinearImpulse(Vector2 impulse, Vector2 point) {
        libGDXBody.applyLinearImpulse(impulse, point, true);
    }

    public void applyLinearImpulseToCenter(Vector2 impulse) {
        libGDXBody.applyLinearImpulseToCenter(impulse, true);
    }

    public void applyAngularImpulse(float impulse) {
        libGDXBody.applyAngularImpulse(impulse, true);
    }

    public void applyTorque(float torque) {
        libGDXBody.applyTorque(torque, true);
    }

    // Damping
    public float getLinearDamping() {
        return libGDXBody.getLinearDamping();
    }

    public void setLinearDamping(float linearDamping) {
        libGDXBody.setLinearDamping(linearDamping);
    }

    public float getAngularDamping() {
        return libGDXBody.getAngularDamping();
    }

    public void setAngularDamping(float angularDamping) {
        libGDXBody.setAngularDamping(angularDamping);
    }

    // Collision filtering
    public short getCategoryBits() {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            return fixture.getFilterData().categoryBits;
        }
        return 0;
    }

    public void setCategoryBits(short categoryBits) {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            fixture.getFilterData().categoryBits = categoryBits;
        }
    }

    public short getMaskBits() {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            return fixture.getFilterData().maskBits;
        }
        return 0;
    }

    public void setMaskBits(short maskBits) {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            fixture.getFilterData().maskBits = maskBits;
        }
    }

    // Shape operations
    public Fixture createFixture(PolygonShape shape) {
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = friction;
        fixtureDef.restitution = restitution;
        return libGDXBody.createFixture(fixtureDef);
    }

    public Fixture createFixture(CircleShape shape) {
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = friction;
        fixtureDef.restitution = restitution;
        return libGDXBody.createFixture(fixtureDef);
    }

    public Fixture createFixture(EdgeShape shape) {
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = friction;
        fixtureDef.restitution = restitution;
        return libGDXBody.createFixture(fixtureDef);
    }

    public Fixture createFixture(ChainShape shape) {
        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = friction;
        fixtureDef.restitution = restitution;
        return libGDXBody.createFixture(fixtureDef);
    }

    public void destroyFixture(Fixture fixture) {
        libGDXBody.destroyFixture(fixture);
    }

    // World access
    public Body getLibGDXBody() {
        return libGDXBody;
    }

    // Active state
    public boolean isActive() {
        return active && libGDXBody.isActive();
    }

    public void setActive(boolean active) {
        this.active = active;
        libGDXBody.setActive(active);
    }

    public boolean isAwake() {
        return libGDXBody.isAwake();
    }

    public void setAwake(boolean awake) {
        libGDXBody.setAwake(awake);
    }

    public boolean isBullet() {
        return libGDXBody.isBullet();
    }

    public void setBullet(boolean bullet) {
        libGDXBody.setBullet(bullet);
    }

    // Gravity
    public boolean isGravityScale() {
        return libGDXBody.isGravityScale();
    }

    public void setGravityScale(float scale) {
        libGDXBody.setGravityScale(scale);
    }

    // Joint creation
    public Joint createRevoluteJoint(RigidBody bodyB, Vector2 anchorA, Vector2 anchorB) {
        RevoluteJointDef jointDef = new RevoluteJointDef();
        jointDef.bodyA = libGDXBody;
        jointDef.bodyB = bodyB.getLibGDXBody();
        jointDef.localAnchorA.set(anchorA);
        jointDef.localAnchorB.set(anchorB);
        return libGDXBody.getWorld().createJoint(jointDef);
    }

    public Joint createDistanceJoint(RigidBody bodyB, Vector2 anchorA, Vector2 anchorB, float length) {
        DistanceJointDef jointDef = new DistanceJointDef();
        jointDef.bodyA = libGDXBody;
        jointDef.bodyB = bodyB.getLibGDXBody();
        jointDef.localAnchorA.set(anchorA);
        jointDef.localAnchorB.set(anchorB);
        jointDef.length = length;
        return libGDXBody.getWorld().createJoint(jointDef);
    }

    public Joint createPrismaticJoint(RigidBody bodyB, Vector2 anchor, Vector2 axis) {
        PrismaticJointDef jointDef = new PrismaticJointDef();
        jointDef.bodyA = libGDXBody;
        jointDef.bodyB = bodyB.getLibGDXBody();
        jointDef.localAnchorA.set(anchor);
        jointDef.localAnchorB.set(bodyB.getLibGDXBody().getPosition().sub(libGDXBody.getPosition()));
        jointDef.localAxisA.set(axis);
        return libGDXBody.getWorld().createJoint(jointDef);
    }

    // World queries
    public boolean containsPoint(Vector2 point) {
        for (Fixture fixture : libGDXBody.getFixtureList()) {
            if (fixture.testPoint(point)) {
                return true;
            }
        }
        return false;
    }

    // For use with World.rayCast
    public boolean rayCast(Vector2 start, Vector2 end, RayCastCallback callback) {
        return libGDXBody.getWorld().rayCast(start, end, callback);
    }

    // Destruction
    public void destroy() {
        libGDXBody.getWorld().destroyBody(libGDXBody);
    }

    // Builder pattern
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private float x = 0;
        private float y = 0;
        private float mass = 1f;
        private BodyType type = BodyType.DYNAMIC;
        private float friction = 0.5f;
        private float restitution = 0.3f;

        public Builder position(float x, float y) {
            this.x = x;
            this.y = y;
            return this;
        }

        public Builder mass(float mass) {
            this.mass = mass;
            if (mass == 0) {
                this.type = BodyType.STATIC;
            }
            return this;
        }

        public Builder type(BodyType type) {
            this.type = type;
            return this;
        }

        public Builder friction(float friction) {
            this.friction = friction;
            return this;
        }

        public Builder restitution(float restitution) {
            this.restitution = restitution;
            return this;
        }

        public RigidBody build() {
            RigidBody body = new RigidBody(x, y, type);
            body.setMass(mass);
            body.setFriction(friction);
            body.setRestitution(restitution);
            return body;
        }
    }
}
