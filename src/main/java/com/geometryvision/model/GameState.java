package com.geometryvision.model;

public class GameState {

    public enum Status { RUNNING, DYING, DEAD }

    private static final double BPM = 129;
    private static final double OFFSET_MS = 0;
    private static final double DURATION_MS = 300_000;
    private static final int BEAT_DIVISOR = 2;

    private Status status;
    private final Player player;
    private final ObstacleManager obstacleManager;
    private final PlatformManager platformManager;
    private final ParticleSystem particleSystem;

    public GameState() {
        this.player = new Player();
        BeatMap beatMap = new BeatMap(BPM, OFFSET_MS, DURATION_MS, BEAT_DIVISOR);
        this.obstacleManager = new ObstacleManager(beatMap);
        this.platformManager = new PlatformManager();
        this.particleSystem = new ParticleSystem();
        this.status = Status.RUNNING;
    }

    public void update(double currentTimeMs) {
        if (status == Status.DYING) {
            particleSystem.update();
            if (particleSystem.isFinished()) status = Status.DEAD;
            return;
        }

        if (status != Status.RUNNING) return;

        platformManager.update();

        Platform platformBelow = platformManager.getGroundBelow(player);
        double currentGroundY = platformBelow != null
                ? platformBelow.getSurfaceY()
                : Player.GROUND_Y;

        player.update(currentGroundY);
        obstacleManager.update(currentTimeMs);

        if (obstacleManager.checkCollision(player)) {
            particleSystem.explode(player.getX(), player.getY());
            status = Status.DYING;
        }
    }

    public void reset() {
        player.reset();
        BeatMap beatMap = new BeatMap(BPM, OFFSET_MS, DURATION_MS, BEAT_DIVISOR);
        obstacleManager.reset();
        platformManager.reset();
        particleSystem.reset();
        status = Status.RUNNING;
    }

    public Player getPlayer() { return player; }
    public ObstacleManager getObstacleManager() { return obstacleManager; }
    public PlatformManager getPlatformManager() { return platformManager; }
    public ParticleSystem getParticleSystem() { return particleSystem; }
    public Status getStatus() { return status; }
    public boolean isRunning() { return status == Status.RUNNING; }
    public boolean isDying() { return status == Status.DYING; }
}
