package com.geometryvision.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ObstacleManager {

    private static final double SPEED = 5.0;
    private static final double SPAWN_X = 850;

    private final List<Obstacle> obstacles = new ArrayList<>();
    private final List<Double> beatTimestamps;
    private final Random random = new Random();
    private int nextBeatIndex;
    private boolean beatJustOccurred;

    public ObstacleManager(BeatMap beatMap) {
        this.beatTimestamps = beatMap.getTimestamps();
        this.nextBeatIndex = 0;
    }

    public void update(double currentTimeMs) {
        for (Obstacle obstacle : obstacles) {
            obstacle.update(SPEED);
        }

        obstacles.removeIf(Obstacle::isOffScreen);

        beatJustOccurred = false;
        while (nextBeatIndex < beatTimestamps.size()
                && currentTimeMs >= beatTimestamps.get(nextBeatIndex)) {
            obstacles.add(new Obstacle(SPAWN_X, randomType()));
            nextBeatIndex++;
            beatJustOccurred = true;
        }
    }

    public boolean checkCollision(Player player) {
        for (Obstacle obstacle : obstacles) {
            if (obstacle.collidesWith(player)) return true;
        }
        return false;
    }

    private ObstacleType randomType() {
        ObstacleType[] types = ObstacleType.values();
        return types[random.nextInt(types.length)];
    }

    public List<Obstacle> getObstacles() { return obstacles; }
    public boolean beatJustOccurred() { return beatJustOccurred; }

    public void reset() {
        obstacles.clear();
        nextBeatIndex = 0;
    }
}
