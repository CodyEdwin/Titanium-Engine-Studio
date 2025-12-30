package com.titanium.engine.networking;

/**
 * Network configuration for the networking engine
 */
public class NetworkConfiguration {

    // Connection settings
    public int defaultPort = 54555;
    public int timeout = 5000;
    public int heartbeatInterval = 2500;
    public int maxConnections = 64;
    public int maxPendingConnections = 10;

    // Protocol settings
    public boolean tcpEnabled = true;
    public boolean udpEnabled = true;
    public int udpBufferSize = 65536;
    public int tcpBufferSize = 65536;

    // Security
    public boolean encryption = false;
    public String encryptionAlgorithm = "AES";
    public int keySize = 256;

    // Client-side prediction
    public boolean clientPrediction = true;
    public int predictionBufferSize = 10;
    public float predictionTime = 0.1f;

    // Lag compensation
    public boolean lagCompensation = true;
    public int lagCompensationFrames = 5;
    public float interpolationTime = 0.1f;

    // Anti-cheat
    public boolean antiCheatEnabled = true;
    public boolean inputValidation = true;
    public int maxPacketRate = 100;

    // Bandwidth management
    public int maxBandwidthPerClient = 1024 * 1024;  // 1 MB/s
    public boolean bandwidthThrottling = true;

    // Reliability
    public int maxRetries = 5;
    public int retryDelay = 100;
    public boolean reliableOrdering = true;

    /**
     * Create a builder for fluent configuration
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final NetworkConfiguration config = new NetworkConfiguration();

        public Builder port(int port) {
            config.defaultPort = port;
            return this;
        }

        public Builder timeout(int timeout) {
            config.timeout = timeout;
            return this;
        }

        public Builder heartbeatInterval(int interval) {
            config.heartbeatInterval = interval;
            return this;
        }

        public Builder maxConnections(int max) {
            config.maxConnections = max;
            return this;
        }

        public Builder tcp(boolean enabled) {
            config.tcpEnabled = enabled;
            return this;
        }

        public Builder udp(boolean enabled) {
            config.udpEnabled = enabled;
            return this;
        }

        public Builder encryption(boolean enabled) {
            config.encryption = enabled;
            return this;
        }

        public Builder clientPrediction(boolean enabled) {
            config.clientPrediction = enabled;
            return this;
        }

        public Builder lagCompensation(boolean enabled) {
            config.lagCompensation = enabled;
            return this;
        }

        public Builder antiCheat(boolean enabled) {
            config.antiCheatEnabled = enabled;
            return this;
        }

        public Builder bandwidthLimit(int bytesPerSecond) {
            config.maxBandwidthPerClient = bytesPerSecond;
            return this;
        }

        public NetworkConfiguration build() {
            return config;
        }
    }
}
