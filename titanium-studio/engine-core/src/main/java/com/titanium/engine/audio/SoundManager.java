package com.titanium.engine.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.math.Vector3;
import java.util.*;

/**
 * Manages sound effect playback with 3D positioning
 */
public class SoundManager {

    private final Map<String, Sound> loadedSounds = new HashMap<>();
    private final List<PlayingSound> activeSounds = new ArrayList<>();
    private float volume = 1.0f;

    public void initialize() {}

    public void update(float deltaTime) {
        // Clean up finished sounds
        activeSounds.removeIf(sound -> !sound.getInstance().isPlaying());
    }

    public void loadSound(String name, String path) {
        Sound sound = Gdx.audio.newSound(Gdx.files.internal(path));
        loadedSounds.put(name, sound);
    }

    public long play(String soundName) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            long id = sound.play(volume);
            activeSounds.add(new PlayingSound(soundName, id, sound));
            return id;
        }
        return -1;
    }

    public long play(String soundName, float volume) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            long id = sound.play(volume * this.volume);
            activeSounds.add(new PlayingSound(soundName, id, sound));
            return id;
        }
        return -1;
    }

    public long playPositional(String soundName, float x, float y, float z) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            long id = sound.play(volume);
            sound.setSoundIdPosition(id, x, y, z);
            activeSounds.add(new PlayingSound(soundName, id, sound, x, y, z));
            return id;
        }
        return -1;
    }

    public long loop(String soundName) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            long id = sound.loop(volume);
            activeSounds.add(new PlayingSound(soundName, id, sound));
            return id;
        }
        return -1;
    }

    public void setVolume(String soundName, float volume) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            this.volume = volume;
        }
    }

    public void setPitch(String soundName, long soundId, float pitch) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            sound.setPitch(soundId, pitch);
        }
    }

    public void stop(String soundName, long soundId) {
        Sound sound = loadedSounds.get(soundName);
        if (sound != null) {
            sound.stop(soundId);
            activeSounds.removeIf(s -> s.getId() == soundId);
        }
    }

    public void stopAll() {
        for (Sound sound : loadedSounds.values()) {
            sound.stop();
        }
        activeSounds.clear();
    }

    public void setVolume(float volume) {
        this.volume = volume;
    }

    public void dispose() {
        for (Sound sound : loadedSounds.values()) {
            sound.dispose();
        }
        loadedSounds.clear();
        activeSounds.clear();
    }

    public static class PlayingSound {
        private final String name;
        private final long id;
        private final Sound sound;
        private float x, y, z;

        public PlayingSound(String name, long id, Sound sound) {
            this.name = name;
            this.id = id;
            this.sound = sound;
        }

        public PlayingSound(String name, long id, Sound sound, float x, float y, float z) {
            this(name, id, sound);
            this.x = x;
            this.y = y;
            this.z = z;
        }

        public String getName() { return name; }
        public long getId() { return id; }
        public Sound getInstance() { return sound; }
        public float getX() { return x; }
        public float getY() { return y; }
        public float getZ() { return z; }
    }
}
