package com.geometryvision.controller;

import com.geometryvision.model.GameState;
import javafx.scene.input.KeyCode;

public class InputHandler {

    private final GameState gameState;
    private final MusicController musicController;

    public InputHandler(GameState gameState, MusicController musicController) {
        this.gameState = gameState;
        this.musicController = musicController;
    }

    public void handleKeyPress(KeyCode key) {
        if (key == KeyCode.SPACE || key == KeyCode.UP) {
            gameState.getPlayer().jump();
        }

        if (key == KeyCode.R) {
            gameState.reset();
            musicController.reset();
        }
    }
}
