package com.titanium.engine.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import java.util.*;

/**
 * Manages background music playback
 */
public class MusicManager {

    private final List<MusicTrack> playlist = new ArrayList<>();
    private Music currentTrack;
    private int currentIndex = 0;
    private boolean shuffle = false;
    private boolean looping = false;
    private float volume = 0.7f;

    public void initialize() {}

    public void update(float deltaTime) {
        if (currentTrack != null && currentTrack.getMusic().isPlaying()) {
            // Check if track ended
            if (currentTrack.getMusic().isPlaying() &&
                currentTrack.getMusic().getPosition() >= currentTrack.getMusic().getDuration()) {
                playNext();
            }
        }
    }

    public void loadTrack(String name, String path) {
        Music music = Gdx.audio.newMusic(Gdx.files.internal(path));
        playlist.add(new MusicTrack(name, music));
    }

    public void play() {
        if (currentTrack != null && !currentTrack.getMusic().isPlaying()) {
            currentTrack.getMusic().setVolume(volume);
            currentTrack.getMusic().setLooping(looping);
            currentTrack.getMusic().play();
        }
    }

    public void pause() {
        if (currentTrack != null) {
            currentTrack.getMusic().pause();
        }
    }

    public void stop() {
        if (currentTrack != null) {
            currentTrack.getMusic().stop();
            currentTrack.getMusic().setPosition(0);
        }
    }

    public void playTrack(int index) {
        if (index >= 0 && index < playlist.size()) {
            stop();
            currentIndex = index;
            currentTrack = playlist.get(currentIndex);
            play();
        }
    }

    public void playNext() {
        int nextIndex = currentIndex;
        if (shuffle) {
            nextIndex = (int) (Math.random() * playlist.size());
        } else {
            nextIndex = (currentIndex + 1) % playlist.size();
        }
        playTrack(nextIndex);
    }

    public void playPrevious() {
        int prevIndex = currentIndex;
        if (currentIndex > 0) {
            prevIndex = currentIndex - 1;
        } else {
            prevIndex = playlist.size() - 1;
        }
        playTrack(prevIndex);
    }

    public void setVolume(float volume) {
        this.volume = volume;
        if (currentTrack != null) {
            currentTrack.getMusic().setVolume(volume);
        }
    }

    public void setShuffle(boolean shuffle) {
        this.shuffle = shuffle;
    }

    public void setLooping(boolean looping) {
        this.looping = looping;
        if (currentTrack != null) {
            currentTrack.getMusic().setLooping(looping);
        }
    }

    public boolean isPlaying() {
        return currentTrack != null && currentTrack.getMusic().isPlaying();
    }

    public void dispose() {
        for (MusicTrack track : playlist) {
            track.getMusic().dispose();
        }
        playlist.clear();
    }

    public static class MusicTrack {
        private final String name;
        private final Music music;

        public MusicTrack(String name, Music music) {
            this.name = name;
            this.music = music;
        }

        public String getName() { return name; }
        public Music getMusic() { return music; }
    }
}
