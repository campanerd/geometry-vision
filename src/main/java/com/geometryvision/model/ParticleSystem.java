package com.geometryvision.model;

import java.util.ArrayList;
import java.util.List;

public class ParticleSystem {

    private final List<Particle> particles = new ArrayList<>();

    public void explode(double playerX, double playerY) {
        particles.clear();
        int grid = 3;
        double partSize = Player.SIZE / (double) grid;

        for (int row = 0; row < grid; row++) {
            for (int col = 0; col < grid; col++) {
                double px = playerX + col * partSize;
                double py = playerY + row * partSize;
                double vx = (Math.random() - 0.5) * 8;
                double vy = (Math.random() - 0.5) * 8 - 4;
                particles.add(new Particle(px, py, vx, vy, partSize));
            }
        }
    }

    public void update() {
        particles.forEach(Particle::update);
        particles.removeIf(Particle::isDead);
    }

    public boolean isFinished() {
        return particles.isEmpty();
    }

    public List<Particle> getParticles() { return particles; }

    public void reset() {
        particles.clear();
    }
}
