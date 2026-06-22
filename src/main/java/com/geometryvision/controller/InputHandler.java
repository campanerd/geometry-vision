package com.geometryvision.controller;

import com.geometryvision.model.GameState;
import javafx.scene.input.KeyCode;

public class InputHandler {

    private final GameState gameState;

    public InputHandler(GameState gameState) {
        this.gameState = gameState;
    }

    public void handleKeyPress(KeyCode key) {
        if (key == KeyCode.SPACE || key == KeyCode.UP) {
            gameState.getPlayer().jump();
        }
    }
}
