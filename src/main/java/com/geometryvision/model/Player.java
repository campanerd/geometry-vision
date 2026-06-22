package com.geometryvision.model;

public class Player {

    public static final int SIZE = 40;
    private static final double GRAVITY = 0.6;
    private static final double JUMP_FORCE = -14;
    public static final double GROUND_Y = 400 - 60 - SIZE;

    private double x;
    private double y;
    private double velocityY;
    private boolean onGround;
    private double rotation;

    public Player() {
        x = 100;
        y = GROUND_Y;
        velocityY = 0;
        onGround = true;
        rotation = 0;
    }

    public void jump() {
        if (onGround) {
            velocityY = JUMP_FORCE;
            onGround = false;
        }
    }

    public void update(double currentGroundY) {
        velocityY += GRAVITY;
        y += velocityY;

        if (y >= currentGroundY) {
            y = currentGroundY;
            velocityY = 0;
            onGround = true;
            rotation = Math.round(rotation / 90.0) * 90;
        } else if (y < currentGroundY && onGround) {
            onGround = false;
        }

        rotation += onGround ? 0 : 5;
    }

    public void reset() {
        x = 100;
        y = GROUND_Y;
        velocityY = 0;
        onGround = true;
        rotation = 0;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getRotation() { return rotation; }
    public boolean isOnGround() { return onGround; }
}
