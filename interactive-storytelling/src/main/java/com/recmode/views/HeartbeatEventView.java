

package com.recmode.views;

public class HeartbeatEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println("\n[PROCESSING SENSOR DATA: BIOMETRIC SIGNAL ACQUISITION]");
        sleep(1000);

        System.out.println("       /\\             /\\             /\\");
        sleep(200);
        System.out.println("  ____/  \\  _________/  \\  _________/  \\  ____");
        sleep(200);
        System.out.println("          \\/             \\/             \\/");

        sleep(800);
        System.out.println("...beating...");
        sleep(1200);

        System.out.println("\n---------------------------------------------------------");
        sleep(400);
        System.out.println("[CRITICAL FAILURE: ASYSTOLE DETECTED THE SIGNAL WAS INTERRUPTED]");
        sleep(1500);
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}