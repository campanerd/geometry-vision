package com.geometryvision.view;

import com.geometryvision.model.GameState;
import com.geometryvision.model.Player;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GameRenderer {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 400;
    private static final int GROUND_HEIGHT = 60;

    private final GraphicsContext gc;

    public GameRenderer(GraphicsContext gc) {
        this.gc = gc;
    }

    public void render(GameState state) {
        drawBackground();
        drawGround();
        drawPlayer(state.getPlayer());
    }

    private void drawBackground() {
        gc.setFill(Color.web("#1a1a2e"));
        gc.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawGround() {
        gc.setFill(Color.web("#16213e"));
        gc.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        gc.setStroke(Color.web("#0f3460"));
        gc.setLineWidth(2);
        gc.strokeLine(0, HEIGHT - GROUND_HEIGHT, WIDTH, HEIGHT - GROUND_HEIGHT);
    }

    private void drawPlayer(Player player) {
        int size = Player.SIZE;

        gc.save();
        gc.translate(player.getX() + size / 2.0, player.getY() + size / 2.0);
        gc.rotate(player.getRotation());
        gc.translate(-size / 2.0, -size / 2.0);

        gc.setFill(Color.LIME);
        gc.fillRect(0, 0, size, size);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(2);
        gc.strokeRect(2, 2, size - 4, size - 4);

        gc.restore();
    }
}
