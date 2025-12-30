package com.titanium.engine.physics;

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
                rigidBody.getWorldTransform(transform.getMatrix());
            } else {
                // Dynamic bodies sync to physics
                transform.setFromPhysics(rigidBody);
            }
        });
    }

    /**
     * Transform component for entity positioning
     */
    public static class Transform extends Component {
        private final com.badlib.math.Matrix4 matrix = new com.badlib.math.Matrix4();
        private final com.badlib.math.Vector3 position = new com.badlib.math.Vector3();
        private final com.badlib.math.Quaternion rotation = new com.badlib.math.Quaternion();

        public Transform() {
            matrix.idt();
        }

        public void setPosition(float x, float y, float z) {
            position.set(x, y, z);
            matrix.setToTranslation(position);
        }

        public void setRotation(float x, float y, float z, float w) {
            rotation.set(x, y, z, w);
            matrix.set(rotation);
        }

        public void setRotation(com.badlib.math.Quaternion q) {
            rotation.set(q);
            matrix.set(rotation);
        }

        public void setScale(float x, float y, float z) {
            matrix.scale(x, y, z);
        }

        public void translate(float x, float y, float z) {
            position.add(x, y, z);
            matrix.translate(x, y, z);
        }

        public void rotate(float angle, float axisX, float axisY, float axisZ) {
            matrix.rotate(axisX, axisY, axisZ, angle);
            matrix.getRotation(rotation);
        }

        public com.badlib.math.Matrix4 getMatrix() {
            return matrix;
        }

        public com.badlib.math.Vector3 getPosition(com.badlib.math.Vector3 out) {
            return out.set(position);
        }

        public com.badlib.math.Quaternion getRotation(com.badlib.math.Quaternion out) {
            return out.set(rotation);
        }

        public void setFromPhysics(RigidBody body) {
            body.getWorldTransform(matrix);
            matrix.getTranslation(position);
            matrix.getRotation(rotation);
        }

        public void setToPhysics(RigidBody body) {
            body.setWorldTransform(matrix);
        }

        @Override
        public Component copy() {
            Transform copy = new Transform();
            copy.matrix.set(matrix);
            copy.position.set(position);
            copy.rotation.set(rotation);
            return copy;
        }
    }
}
