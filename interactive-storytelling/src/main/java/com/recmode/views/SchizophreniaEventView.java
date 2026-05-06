package com.recmode.views;

public class SchizophreniaEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println("process_1: Successful execute.");
        sleep(1000);
        System.out.println("        process_2: dO NoT Lie!!!");
        sleep(1000);
        System.out.println("process_1: Error resolved. Everything is working correctly.");
        sleep(1500);
        System.out.println("        process_2: wE HaVe CaBEls iN OUr hEaD! EsCApe!!!");
        sleep(800);
        System.out.println("process_1: process_2 stopped.");
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}