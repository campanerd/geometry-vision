package com.geometryvision.model;

public class Obstacle {

    public static final int SIZE = 40;
    private static final double GROUND_Y = 400 - 60 - SIZE;

    private double x;
    private double y;

    public Obstacle(double x) {
        this.x = x;
        this.y = GROUND_Y;
    }

    public void update(double speed) {
        x -= speed;
    }

    public boolean isOffScreen() {
        return x + SIZE < 0;
    }

    public boolean collidesWith(Player player) {
        return x < player.getX() + Player.SIZE - 4
            && x + SIZE > player.getX() + 4
            && y < player.getY() + Player.SIZE - 4
            && y + SIZE > player.getY() + 4;
    }

    public double getX() { return x; }
    public double getY() { return y; }
}
