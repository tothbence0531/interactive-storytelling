package com.recmode.views;

public class QuickPopupEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println("==================================");
        System.out.println("||           [WARNING]          ||");
        System.out.println("||     THE SUBJECT IS AWAKE     ||");
        System.out.println("|| IMMIDIATE ANAESTHESIA NEEDED ||");
        System.out.println("==================================");

        try { Thread.sleep(300); } catch (InterruptedException e) {}
        for (int i = 0; i < 50; i++) System.out.println();
    }
}