package com.titanium.engine.physics;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Matrix4;
import com.titanium.engine.ecs.ECSManager;
import com.titanium.engine.ecs.ECSSystem;
import com.titanium.engine.ecs.Component;

/**
 * ECS System for physics synchronization
 * Syncs physics body positions with entity transforms
 */
public class PhysicsSystem extends ECSSystem {

    @Override
    public void update(float deltaTime) {
        // Process all entities with physics components
        getECSManager().query(Transform.class, RigidBody.class).forEach(entity -> {
            Transform transform = entity.getComponent(Transform.class);
            RigidBody rigidBody = entity.getComponent(RigidBody.class);

            if (rigidBody.isKinematic()) {
                // Kinematic bodies control their transform
                transform.setFromPhysics(rigidBody);
            } else {
                // Dynamic bodies sync to physics
                transform.setFromPhysics(rigidBody);
            }
        });
    }

    /**
     * Transform component for entity positioning
     * Supports both 2D and 3D positioning
     */
    public static class Transform extends Component {
        // 2D position (used for Box2D physics)
        private final Vector2 position2D = new Vector2();

        // 3D position (used for rendering and 3D physics)
        private final Vector3 position = new Vector3();
        private final Quaternion rotation = new Quaternion();
        private final Matrix4 matrix = new Matrix4();

        // Is this a 2D entity?
        private boolean is2D = true;
        private float zDepth = 0;

        public Transform() {
            matrix.idt();
        }

        // 2D methods
        public void setPosition(float x, float y) {
            this.is2D = true;
            this.position2D.set(x, y);
            this.position.set(x, y, zDepth);
            updateMatrix();
        }

        public Vector2 getPosition2D(Vector2 out) {
            return out.set(position2D);
        }

        public float getX() {
            return position2D.x;
        }

        public float getY() {
            return position2D.y;
        }

        public void setZDepth(float z) {
            this.zDepth = z;
            this.position.set(position2D.x, position2D.y, z);
        }

        public float getZDepth() {
            return zDepth;
        }

        // 3D methods
        public void setPosition(float x, float y, float z) {
            this.is2D = false;
            this.position.set(x, y, z);
            this.position2D.set(x, y);
            this.zDepth = z;
            updateMatrix();
        }

        public Vector3 getPosition(Vector3 out) {
            return out.set(position);
        }

        public Vector3 getPosition3D() {
            return new Vector3(position);
        }

        // Rotation (3D)
        public void setRotation(float x, float y, float z, float w) {
            rotation.set(x, y, z, w);
            updateMatrix();
        }

        public void setRotation(Quaternion q) {
            rotation.set(q);
            updateMatrix();
        }

        public void setRotationFromEuler(float pitch, float yaw, float roll) {
            rotation.setEulerAngles(pitch, yaw, roll);
            updateMatrix();
        }

        public Quaternion getRotation(Quaternion out) {
            return out.set(rotation);
        }

        public float getRotationAngle() {
            return rotation.getAngle();
        }

        public float getRotationAngleRad() {
            return (float) Math.toRadians(rotation.getAngle());
        }

        // Scale
        public void setScale(float x, float y) {
            // 2D scale
            matrix.scale(x, y, 1);
        }

        public void setScale(float x, float y, float z) {
            // 3D scale
            matrix.scale(x, y, z);
        }

        public Vector3 getScale(Vector3 out) {
            // Note: This extracts scale from matrix - simplified
            return out.set(1, 1, 1);
        }

        // Translation
        public void translate(float x, float y) {
            if (is2D) {
                position2D.add(x, y);
                position.set(position2D.x, position2D.y, zDepth);
            }
            matrix.translate(x, y, is2D ? 0 : zDepth);
        }

        public void translate(float x, float y, float z) {
            this.is2D = false;
            position.add(x, y, z);
            position2D.set(position.x, position.y);
            matrix.translate(x, y, z);
        }

        // Rotation operations
        public void rotate(float angle, float axisX, float axisY, float axisZ) {
            matrix.rotate(axisX, axisY, axisZ, angle);
            matrix.getRotation(rotation);
        }

        public void rotateAround(float x, float y, float z, float angle) {
            matrix.translate(x, y, z);
            matrix.rotate(0, 0, 1, angle);
            matrix.translate(-x, -y, -z);
        }

        // Matrix access
        public Matrix4 getMatrix() {
            return matrix;
        }

        public Matrix4 getLocalMatrix() {
            return new Matrix4(matrix);
        }

        // Physics sync for 2D Box2D
        public void setFromPhysics(RigidBody body) {
            Vector2 pos = body.getPosition();
            float angle = body.getAngle();

            this.position2D.set(pos);
            this.position.set(pos.x, pos.y, zDepth);
            this.rotation.setFromAxisAngle(0, 0, 1, (float) Math.toDegrees(angle));

            // Update matrix
            matrix.idt();
            matrix.translate(position);
            matrix.rotate(0, 0, 1, (float) Math.toDegrees(angle));
        }

        public void setToPhysics(RigidBody body) {
            body.setPosition(position2D);
            body.setRotation((float) Math.toDegrees(rotation.getAngle()));
        }

        // Physics sync for 3D (would need different RigidBody for Bullet)
        public void setFromPhysics3D(com.badlogic.gdx.physics.bullet.types.btRigidBody body) {
            // Would integrate with Bullet Physics for 3D
        }

        public void setToPhysics3D(com.badlogic.gdx.physics.bullet.types.btRigidBody body) {
            // Would integrate with Bullet Physics for 3D
        }

        // Utility
        public void lookAt(float x, float y, float z) {
            // Make this transform look at the target point
            // Implementation depends on use case
        }

        public Transform copy() {
            Transform copy = new Transform();
            copy.position2D.set(position2D);
            copy.position.set(position);
            copy.rotation.set(rotation);
            copy.matrix.set(matrix);
            copy.is2D = is2D;
            copy.zDepth = zDepth;
            return copy;
        }

        @Override
        public Component copy() {
            return copy();
        }

        private void updateMatrix() {
            matrix.idt();
            matrix.translate(position);
            matrix.mul(rotation.toMatrix4());
        }
    }
}
