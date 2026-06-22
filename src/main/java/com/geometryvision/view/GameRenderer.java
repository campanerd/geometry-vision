package com.geometryvision.view;

import com.geometryvision.model.GameState;
import com.geometryvision.model.Obstacle;
import com.geometryvision.model.Player;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class GameRenderer {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 400;
    private static final int GROUND_HEIGHT = 60;

    private static final int PULSE_DURATION = 12;

    private final GraphicsContext gc;
    private int pulseFrames = 0;

    public GameRenderer(GraphicsContext gc) {
        this.gc = gc;
    }

    public void render(GameState state) {
        if (state.getObstacleManager().beatJustOccurred()) {
            pulseFrames = PULSE_DURATION;
        }

        drawBackground();
        drawGround();
        drawObstacles(state);
        drawPlayer(state.getPlayer());

        if (!state.isRunning()) {
            drawDeathScreen();
        }
    }

    private void drawBackground() {
        double pulseIntensity = (double) pulseFrames / PULSE_DURATION;
        Color base = Color.web("#1a1a2e");
        Color bright = Color.web("#2a2a5e");
        Color bg = base.interpolate(bright, pulseIntensity);

        gc.setFill(bg);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        if (pulseFrames > 0) pulseFrames--;
    }

    private void drawGround() {
        gc.setFill(Color.web("#16213e"));
        gc.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        gc.setStroke(Color.web("#0f3460"));
        gc.setLineWidth(2);
        gc.strokeLine(0, HEIGHT - GROUND_HEIGHT, WIDTH, HEIGHT - GROUND_HEIGHT);
    }

    private void drawObstacles(GameState state) {
        for (Obstacle obstacle : state.getObstacleManager().getObstacles()) {
            gc.setFill(Color.web("#e94560"));
            gc.fillRect(obstacle.getX(), obstacle.getY(), Obstacle.SIZE, Obstacle.SIZE);

            gc.setStroke(Color.web("#ff6b6b"));
            gc.setLineWidth(2);
            gc.strokeRect(obstacle.getX() + 2, obstacle.getY() + 2, Obstacle.SIZE - 4, Obstacle.SIZE - 4);
        }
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

    private void drawDeathScreen() {
        gc.setFill(Color.color(0, 0, 0, 0.6));
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", 48));
        gc.setTextAlign(TextAlignment.CENTER);
        gc.fillText("FOI QUASE!", WIDTH / 2.0, HEIGHT / 2.0 - 20);

        gc.setFont(Font.font("Arial", 20));
        gc.fillText("Pressione R para reiniciar", WIDTH / 2.0, HEIGHT / 2.0 + 30);
    }
}
