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
    private AnimationTimer timer;

    public GameLoop() {
        Canvas canvas = new Canvas(800, 400);
        this.gameState = new GameState();
        this.renderer = new GameRenderer(canvas.getGraphicsContext2D());
        this.inputHandler = new InputHandler(gameState);
        getChildren().add(canvas);
    }

    public void start() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                gameState.update();
                renderer.render(gameState);
            }
        };
        timer.start();
    }

    public InputHandler getInputHandler() {
        return inputHandler;
    }
}
