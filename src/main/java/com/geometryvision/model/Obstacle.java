package com.geometryvision.model;

public class Obstacle {

    public static final int SIZE = 40;
    private static final double GROUND_Y = 400 - 60 - SIZE;

    private double x;
    private double y;
    private final ObstacleType type;
    private final double height;

    public Obstacle(double x, ObstacleType type) {
        this.x = x;
        this.type = type;

        switch (type) {
            case DOUBLE -> { this.height = SIZE * 2; this.y = GROUND_Y - SIZE; }
            case SPIKE  -> { this.height = SIZE;     this.y = GROUND_Y; }
            default     -> { this.height = SIZE;     this.y = GROUND_Y; }
        }
    }

    public void update(double speed) {
        x -= speed;
    }

    public boolean isOffScreen() {
        return x + SIZE < 0;
    }

    public boolean collidesWith(Player player) {
        double hitboxInset = type == ObstacleType.SPIKE ? 8 : 4;
        return x < player.getX() + Player.SIZE - hitboxInset
            && x + SIZE > player.getX() + hitboxInset
            && y < player.getY() + Player.SIZE - hitboxInset
            && y + height > player.getY() + hitboxInset;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getHeight() { return height; }
    public ObstacleType getType() { return type; }
}
