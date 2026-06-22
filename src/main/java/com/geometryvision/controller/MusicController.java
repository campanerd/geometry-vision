package com.geometryvision.controller;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

public class MusicController {

    private final MediaPlayer mediaPlayer;

    public MusicController(String resourcePath) {
        String uri = getClass().getResource(resourcePath).toExternalForm();
        mediaPlayer = new MediaPlayer(new Media(uri));
    }

    public void play() { mediaPlayer.play(); }

    public void stop() { mediaPlayer.stop(); }

    public void reset() {
        mediaPlayer.seek(Duration.ZERO);
        mediaPlayer.play();
    }

    public double getCurrentTimeMs() {
        return mediaPlayer.getCurrentTime().toMillis();
    }
}
