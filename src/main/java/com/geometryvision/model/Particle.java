package com.geometryvision.model;

public class Particle {

    private static final double GRAVITY = 0.4;

    private double x;
    private double y;
    private double velocityX;
    private double velocityY;
    private double rotation;
    private double rotationSpeed;
    private double alpha;
    private final double size;

    public Particle(double x, double y, double velocityX, double velocityY, double size) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.size = size;
        this.rotation = 0;
        this.rotationSpeed = (Math.random() - 0.5) * 10;
        this.alpha = 1.0;
    }

    public void update() {
        velocityY += GRAVITY;
        x += velocityX;
        y += velocityY;
        rotation += rotationSpeed;
        alpha -= 0.02;
    }

    public boolean isDead() {
        return alpha <= 0;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRotation() { return rotation; }
    public double getAlpha() { return alpha; }
    public double getSize() { return size; }
}
