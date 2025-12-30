package com.titanium.engine.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.AudioDevice;
import com.badlogic.gdx.math.Vector3;

/**
 * Audio Engine - Manages all audio playback and processing
 *
 * Provides:
 * - 3D positional audio
 * - HRTF spatial audio
 * - Environmental reverb zones
 * - Audio mixing and effects
 */
public class AudioEngine {

    private AudioConfiguration config;
    private AudioDevice audioDevice;
    private MusicManager musicManager;
    private SoundManager soundManager;

    public void initialize(AudioConfiguration config) {
        this.config = config;

        // Initialize audio device
        this.audioDevice = Gdx.audio.newAudioDevice(config.sampleRate, config.monoSources > 0);

        this.musicManager = new MusicManager();
        this.soundManager = new SoundManager();
    }

    public void create() {
        musicManager.initialize();
        soundManager.initialize();
    }

    public void update(float deltaTime) {
        musicManager.update(deltaTime);
        soundManager.update(deltaTime);
    }

    public void dispose() {
        musicManager.dispose();
        soundManager.dispose();
        audioDevice.dispose();
    }

    // Public API
    public MusicManager getMusicManager() {
        return musicManager;
    }

    public SoundManager getSoundManager() {
        return soundManager;
    }

    public void setListenerPosition(float x, float y, float z) {
        audioDevice.setListenerPosition(x, y, z);
    }

    public void setListenerOrientation(float forwardX, float forwardY, float forwardZ,
                                        float upX, float upY, float upZ) {
        audioDevice.setListenerOrientation(forwardX, forwardY, forwardZ, upX, upY, upZ);
    }

    public void setMasterVolume(float volume) {
        audioDevice.setMasterVolume(volume);
    }

    /**
     * Audio configuration
     */
    public static class AudioConfiguration {
        public int sampleRate = 44100;
        public boolean monoSources = true;
        public int maxSimultaneousSounds = 32;
        public boolean hrtfEnabled = false;
        public float masterVolume = 1.0f;
        public float musicVolume = 0.7f;
        public float soundVolume = 1.0f;
    }
}
