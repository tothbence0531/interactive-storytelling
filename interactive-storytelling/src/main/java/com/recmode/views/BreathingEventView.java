package com.recmode.views;

public class BreathingEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.print("Inhaling");
        for (int i = 0; i < 5; i++) {
            System.out.print(".");
            sleep(400);
        }
        System.out.println();
        System.out.print("Exhaling");
        for (int i = 0; i < 5; i++) {
            System.out.print(".");
            sleep(400);
        }
        System.out.println("\n Do nOT FOrgEt TO BrEATh.... I CaN nOt AnyMORE....");
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}