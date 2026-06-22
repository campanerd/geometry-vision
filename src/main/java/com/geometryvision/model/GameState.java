package com.geometryvision.model;

public class GameState {

    public enum Status {
        RUNNING, DEAD, PAUSED
    }

    private Status status;
    private final Player player;

    public GameState() {
        this.player = new Player();
        this.status = Status.RUNNING;
    }

    public void update() {
        if (status == Status.RUNNING) {
            player.update();
        }
    }

    public void reset() {
        status = Status.RUNNING;
        player.update();
    }

    public Player getPlayer() { return player; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public boolean isRunning() { return status == Status.RUNNING; }
}
