package com.geometryvision.controller;

import com.geometryvision.model.GameState;
import com.geometryvision.view.GameRenderer;
import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;

public class GameLoop extends Pane {

    private final GameState gameState;
    private final GameRenderer renderer;
    private final InputHandler inputHandler;
    private final MusicController musicController;
    private AnimationTimer timer;

    public GameLoop() {
        Canvas canvas = new Canvas(800, 400);
        this.gameState = new GameState();
        this.renderer = new GameRenderer(canvas.getGraphicsContext2D());
        this.musicController = new MusicController("/music/song.mp3");
        this.inputHandler = new InputHandler(gameState, musicController);
        getChildren().add(canvas);
    }

    public void start() {
        musicController.play();

        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double currentTimeMs = musicController.getCurrentTimeMs();
                gameState.update(currentTimeMs);
                renderer.render(gameState);
            }
        };
        timer.start();
    }

    public InputHandler getInputHandler() {
        return inputHandler;
    }
}
