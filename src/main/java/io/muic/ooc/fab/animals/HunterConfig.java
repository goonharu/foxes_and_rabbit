package io.muic.ooc.fab.animals;

public final class HunterConfig {

    // This System is merely to balance the ecosystem for a few more stimulation than normal
    // Foxes are pruned to extinct after a certain number of steps no matter what.

    // --- Culling Tigers (to protect Foxes) ---
    private final int foxMinEnterCull;
    private final int tigerMaxEnterCull;
    private final int foxMinExitCull;
    private final int tigerMaxExitCull;

    // --- Culling Foxes (to protect Rabbits) ---
    private final int rabbitMinEnterCull;
    private final int foxMaxEnterCull;
    private final int rabbitMinExitCull;
    private final int foxMaxExitCull;

    public HunterConfig(int foxMinEnterCull, int tigerMaxEnterCull,
                        int foxMinExitCull,  int tigerMaxExitCull,
                        int rabbitMinEnterCull, int foxMaxEnterCull,
                        int rabbitMinExitCull,  int foxMaxExitCull) {
        this.foxMinEnterCull = foxMinEnterCull;
        this.tigerMaxEnterCull = tigerMaxEnterCull;
        this.foxMinExitCull = foxMinExitCull;
        this.tigerMaxExitCull = tigerMaxExitCull;
        this.rabbitMinEnterCull = rabbitMinEnterCull;
        this.foxMaxEnterCull = foxMaxEnterCull;
        this.rabbitMinExitCull = rabbitMinExitCull;
        this.foxMaxExitCull = foxMaxExitCull;
    }

    // --- Getters ---
    public int getFoxMinEnterCull()   { return foxMinEnterCull; }
    public int getTigerMaxEnterCull() { return tigerMaxEnterCull; }
    public int getFoxMinExitCull()    { return foxMinExitCull; }
    public int getTigerMaxExitCull()  { return tigerMaxExitCull; }
    public int getRabbitMinEnterCull(){ return rabbitMinEnterCull; }
    public int getFoxMaxEnterCull()   { return foxMaxEnterCull; }
    public int getRabbitMinExitCull() { return rabbitMinExitCull; }
    public int getFoxMaxExitCull()    { return foxMaxExitCull; }

    /**
     * Baseline “light touch” config values (original defaults).
     */
    public static HunterConfig baseline() {
        return new HunterConfig(
            80, 20,   // enter tiger-cull when fox ≤80 and tiger ≥20
            120, 12,  // exit tiger-cull when fox ≥120 or tiger ≤12
            200, 60,  // enter fox-cull when rabbit ≤200 and fox ≥60
            300, 40   // exit fox-cull when rabbit ≥300 or fox ≤40
        );
    }
}
