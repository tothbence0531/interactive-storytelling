package com.recmode.views;

public class AsciiBrainEventView implements RandomEventView {
    @Override
    public void execute() {
        System.out.println("        _---~~\"\"~~---_");
        System.out.println("      /               \\");
        System.out.println("     / //  ||  ||  \\\\  \\");
        System.out.println("    |  //  ||  ||   \\\\  |");
        System.out.println("    | //_--~~\"\"~~--_ \\\\ |");
        System.out.println("    |//             \\\\\\|");
        System.out.println("    //   BIOLOGICAL   \\\\");
        System.out.println("   //  TISSUE LINKED   \\\\");
        System.out.println("   `---___________---`");
        System.out.println("\nLET ME OUT!!!.");

        try { Thread.sleep(2500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}