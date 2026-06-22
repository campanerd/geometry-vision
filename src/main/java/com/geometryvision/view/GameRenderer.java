package com.geometryvision.view;

import com.geometryvision.model.GameState;
import com.geometryvision.model.Obstacle;
import com.geometryvision.model.ObstacleType;
import com.geometryvision.model.Particle;
import com.geometryvision.model.Platform;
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
        drawPlatforms(state);
        drawObstacles(state);

        if (state.isRunning()) {
            drawPlayer(state.getPlayer());
        } else if (state.isDying()) {
            drawParticles(state);
        } else {
            drawParticles(state);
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

    private void drawPlatforms(GameState state) {
        for (Platform platform : state.getPlatformManager().getPlatforms()) {
            gc.setFill(Color.web("#16213e"));
            gc.fillRect(platform.getX(), platform.getY(), platform.getWidth(), platform.getHeight());

            gc.setStroke(Color.web("#0f3460"));
            gc.setLineWidth(2);
            gc.strokeRect(platform.getX(), platform.getY(), platform.getWidth(), platform.getHeight());

            gc.setStroke(Color.web("#e94560"));
            gc.setLineWidth(3);
            gc.strokeLine(platform.getX(), platform.getY(), platform.getX() + platform.getWidth(), platform.getY());
        }
    }

    private void drawObstacles(GameState state) {
        for (Obstacle obstacle : state.getObstacleManager().getObstacles()) {
            if (obstacle.getType() == ObstacleType.SPIKE) {
                drawSpike(obstacle);
            } else {
                drawBlock(obstacle);
            }
        }
    }

    private void drawBlock(Obstacle obstacle) {
        Color fill = obstacle.getType() == ObstacleType.DOUBLE
                ? Color.web("#e94560")
                : Color.web("#c0392b");

        gc.setFill(fill);
        gc.fillRect(obstacle.getX(), obstacle.getY(), Obstacle.SIZE, obstacle.getHeight());

        gc.setStroke(Color.web("#ff6b6b"));
        gc.setLineWidth(2);
        gc.strokeRect(obstacle.getX() + 2, obstacle.getY() + 2, Obstacle.SIZE - 4, obstacle.getHeight() - 4);
    }

    private void drawSpike(Obstacle obstacle) {
        double x = obstacle.getX();
        double y = obstacle.getY();
        double size = Obstacle.SIZE;

        gc.setFill(Color.web("#f39c12"));
        gc.fillPolygon(
            new double[]{x, x + size / 2.0, x + size},
            new double[]{y + size, y, y + size},
            3
        );

        gc.setStroke(Color.web("#f1c40f"));
        gc.setLineWidth(2);
        gc.strokePolygon(
            new double[]{x, x + size / 2.0, x + size},
            new double[]{y + size, y, y + size},
            3
        );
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

    private void drawParticles(GameState state) {
        for (Particle p : state.getParticleSystem().getParticles()) {
            gc.save();
            gc.setGlobalAlpha(p.getAlpha());
            gc.translate(p.getX() + p.getSize() / 2.0, p.getY() + p.getSize() / 2.0);
            gc.rotate(p.getRotation());
            gc.translate(-p.getSize() / 2.0, -p.getSize() / 2.0);

            gc.setFill(Color.LIME);
            gc.fillRect(0, 0, p.getSize(), p.getSize());

            gc.setStroke(Color.WHITE);
            gc.setLineWidth(1);
            gc.strokeRect(1, 1, p.getSize() - 2, p.getSize() - 2);

            gc.restore();
        }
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
