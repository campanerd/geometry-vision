package com.geometryvision.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PlatformManager {

    private static final double GROUND_Y = 400 - 60;
    private static final int[] HEIGHTS = {80, 120};
    private static final int[] WIDTHS = {120, 200, 280};

    private final List<Platform> platforms = new ArrayList<>();
    private final Random random = new Random();
    private double distanceToNextSpawn = 800;

    public void update() {
        platforms.forEach(Platform::update);
        platforms.removeIf(Platform::isOffScreen);

        distanceToNextSpawn -= 5.0;
        if (distanceToNextSpawn <= 0) {
            spawnPlatform();
            distanceToNextSpawn = 700 + random.nextInt(500);
        }
    }

    private void spawnPlatform() {
        double height = HEIGHTS[random.nextInt(HEIGHTS.length)];
        double width = WIDTHS[random.nextInt(WIDTHS.length)];
        double y = GROUND_Y - height;
        platforms.add(new Platform(900, y, width, height));
    }

    public Platform getGroundBelow(Player player) {
        for (Platform platform : platforms) {
            if (platform.isPlayerAbove(player)) return platform;
        }
        return null;
    }

    public List<Platform> getPlatforms() { return platforms; }

    public void reset() {
        platforms.clear();
        distanceToNextSpawn = 800;
    }
}
