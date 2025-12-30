package com.titanium.engine.audio;

/**
 * Audio configuration for the audio engine
 */
public class AudioConfiguration {

    // Device settings
    public int sampleRate = 44100;
    public int bufferSize = 512;
    public int maxSimultaneousSounds = 64;
    public int maxMusicTracks = 8;

    // Volume levels
    public float masterVolume = 1.0f;
    public float musicVolume = 0.7f;
    public float soundVolume = 1.0f;
    public float voiceVolume = 1.0f;

    // 3D Audio settings
    public boolean spatialAudio = true;
    public boolean hrtfEnabled = false;
    public float distanceModel = 1.0f;  // Linear by default
    public float referenceDistance = 1.0f;
    public float maxDistance = 100.0f;
    public float rolloffFactor = 1.0f;

    // Environmental audio
    public boolean reverbEnabled = false;
    public float reverbIntensity = 0.5f;

    // Performance
    public boolean audioStreaming = true;
    public int streamBufferSize = 4096;

    // Platform-specific
    public boolean useOpenALSoft = true;

    /**
     * Create a builder for fluent configuration
     */
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final AudioConfiguration config = new AudioConfiguration();

        public Builder sampleRate(int rate) {
            config.sampleRate = rate;
            return this;
        }

        public Builder bufferSize(int size) {
            config.bufferSize = size;
            return this;
        }

        public Builder maxSimultaneousSounds(int max) {
            config.maxSimultaneousSounds = max;
            return this;
        }

        public Builder masterVolume(float volume) {
            config.masterVolume = Math.max(0, Math.min(1, volume));
            return this;
        }

        public Builder musicVolume(float volume) {
            config.musicVolume = Math.max(0, Math.min(1, volume));
            return this;
        }

        public Builder soundVolume(float volume) {
            config.soundVolume = Math.max(0, Math.min(1, volume));
            return this;
        }

        public Builder spatialAudio(boolean enabled) {
            config.spatialAudio = enabled;
            return this;
        }

        public Builder hrtf(boolean enabled) {
            config.hrtfEnabled = enabled;
            return this;
        }

        public Builder reverb(boolean enabled) {
            config.reverbEnabled = enabled;
            return this;
        }

        public Builder referenceDistance(float distance) {
            config.referenceDistance = distance;
            return this;
        }

        public Builder maxDistance(float distance) {
            config.maxDistance = distance;
            return this;
        }

        public AudioConfiguration build() {
            return config;
        }
    }
}
