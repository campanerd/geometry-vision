package com.geometryvision.model;

public class GameState {

    public enum Status { RUNNING, DEAD }

    // Configurações da música "COULD BE WRONG" - LOSTBOYJAY
    private static final double BPM = 129;
    private static final double OFFSET_MS = 0;
    private static final double DURATION_MS = 300_000; // 5 minutos
    private static final int BEAT_DIVISOR = 2; // spawna a cada 2 beats

    private Status status;
    private final Player player;
    private final ObstacleManager obstacleManager;

    public GameState() {
        this.player = new Player();
        BeatMap beatMap = new BeatMap(BPM, OFFSET_MS, DURATION_MS, BEAT_DIVISOR);
        this.obstacleManager = new ObstacleManager(beatMap);
        this.status = Status.RUNNING;
    }

    public void update(double currentTimeMs) {
        if (status != Status.RUNNING) return;

        player.update();
        obstacleManager.update(currentTimeMs);

        if (obstacleManager.checkCollision(player)) {
            status = Status.DEAD;
        }
    }

    public void reset() {
        player.reset();
        BeatMap beatMap = new BeatMap(BPM, OFFSET_MS, DURATION_MS, BEAT_DIVISOR);
        obstacleManager.reset();
        status = Status.RUNNING;
    }

    public Player getPlayer() { return player; }
    public ObstacleManager getObstacleManager() { return obstacleManager; }
    public Status getStatus() { return status; }
    public boolean isRunning() { return status == Status.RUNNING; }
}
