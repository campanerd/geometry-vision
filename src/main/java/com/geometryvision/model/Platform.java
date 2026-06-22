package com.geometryvision.model;

public class Platform {

    private static final double SPEED = 5.0;

    private double x;
    private final double y;
    private final double width;
    private final double height;

    public Platform(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void update() {
        x -= SPEED;
    }

    public boolean isOffScreen() {
        return x + width < 0;
    }

    public boolean isPlayerAbove(Player player) {
        return player.getX() + Player.SIZE > x
            && player.getX() < x + width
            && player.getY() + Player.SIZE >= y
            && player.getY() + Player.SIZE <= y + SPEED + 2;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getSurfaceY() { return y - Player.SIZE; }
}
