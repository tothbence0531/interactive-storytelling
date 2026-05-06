package com.recmode.views;

public class MemoryDumpEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println("FATAL ERROR: DUMPING PHYSICAL MEMORY");
        sleep(500);
        System.out.println("0x00A1: 00 1F 2A [SYS_BOOT]");
        System.out.println("0x00A2: F1 8B 90 [MOTHER_SMILE.DAT]");
        System.out.println("0x00A3: 11 22 33 [BUKSI_BARKING_1998.WAV]");
        System.out.println("0x00A4: FF FF FF [I_DO_NOT_WANT_TO_DIE.TXT]");
        sleep(2000);
        System.out.println("Memory dump interrupted. Deleting...");
    }

    private void sleep(int ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}