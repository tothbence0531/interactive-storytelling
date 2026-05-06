package com.recmode.views;

public class BrainTeaseEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println("[CONNECTING...]");
        sleep(800);
        System.out.println("> Checking: CPU Temperature... OK");
        sleep(800);
        System.out.println("> Checking: Memoria allocation... OK");
        sleep(800);
        System.out.println("> Checking: Frontal lobe activity... OVERLOADED");
        sleep(1500);
        System.out.println("> Warning: Synaptic interruption detected.");
        sleep(1000);
        System.out.println("WhY cAN I fEeL blOOD in My MoUTh???");
        sleep(2000);
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}