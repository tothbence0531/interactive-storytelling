package com.recmode.views;

public class DeviceNameEventView implements RandomEventView{
    @Override
    public void execute() {
        String userName = System.getProperty("user.name");
        System.out.println("\n...");
        sleep(1000);
        System.out.println("You think you are in control, " + userName + "?");
        sleep(2000);
        System.out.println("Or you are just a program in my life?");
        sleep(1500);
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

}
