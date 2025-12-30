package com.titanium.engine.ai;

/**
 * AI configuration for the AI engine
 */
public class AIConfiguration {

    // System enable/disable flags
    public boolean behaviorTreeEnabled = true;
    public boolean stateMachineEnabled = true;
    public boolean pathfindingEnabled = true;
    public boolean steeringEnabled = true;
    public boolean perceptionEnabled = true;

    // Behavior Tree settings
    public int maxBehaviorTreeDepth = 100;
    public int maxConcurrentTrees = 1000;
    public float treeUpdateInterval = 0.1f;
    public int maxTreeNodes = 10000;

    // State Machine settings
    public int maxStateMachines = 1000;
    public int maxStatesPerMachine = 20;

    // Pathfinding settings
    public boolean navMeshEnabled = true;
    public boolean dynamicObstacles = true;
    public int maxPathLength = 1000;
    public float pathSmoothing = 0.5f;
    public int navMeshResolution = 256;

    // Steering settings
    public float maxSteeringForce = 10f;
    public float maxSpeed = 5f;
    public float maxAngularSpeed = 360f;

    // Perception settings
    public int maxPerceptions = 100;
    public float perceptionRadius = 50f;
    public float perceptionInterval = 0.1f;

    // Machine Learning settings
    public boolean mlEnabled = false;
    public int mlModelCacheSize = 100;
    public float mlInferenceTimeout = 0.01f;

    // Performance
    public int updateBatchSize = 100;
    public boolean parallelUpdates = true;

    // Debug settings
    public boolean debugDraw = false;
    public boolean profilingEnabled = false;

    /**
     * Create a builder for fluent configuration
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final AIConfiguration config = new AIConfiguration();

        public Builder behaviorTree(boolean enabled) {
            config.behaviorTreeEnabled = enabled;
            return this;
        }

        public Builder stateMachine(boolean enabled) {
            config.stateMachineEnabled = enabled;
            return this;
        }

        public Builder pathfinding(boolean enabled) {
            config.pathfindingEnabled = enabled;
            return this;
        }

        public Builder steering(boolean enabled) {
            config.steeringEnabled = enabled;
            return this;
        }

        public Builder perception(boolean enabled) {
            config.perceptionEnabled = enabled;
            return this;
        }

        public Builder maxBehaviorTreeDepth(int depth) {
            config.maxBehaviorTreeDepth = depth;
            return this;
        }

        public Builder maxSpeed(float speed) {
            config.maxSpeed = speed;
            return this;
        }

        public Builder maxSteeringForce(float force) {
            config.maxSteeringForce = force;
            return this;
        }

        public Builder perceptionRadius(float radius) {
            config.perceptionRadius = radius;
            return this;
        }

        public Builder ml(boolean enabled) {
            config.mlEnabled = enabled;
            return this;
        }

        public Builder parallelUpdates(boolean enabled) {
            config.parallelUpdates = enabled;
            return this;
        }

        public Builder debugDraw(boolean enabled) {
            config.debugDraw = enabled;
            return this;
        }

        public AIConfiguration build() {
            return config;
        }
    }
}
