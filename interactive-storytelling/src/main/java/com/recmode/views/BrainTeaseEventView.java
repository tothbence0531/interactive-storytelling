package com.recmode.views;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;


import com.recmode.utils.ClearTerminal;
import com.recmode.utils.Sleep;
import com.recmode.utils.TextStyles;

public class BrainTeaseEventView implements RandomEventView {

    private final String jumpscareArt =
        ".                       -+*#%%@@@@@@@@@@%%#%%%%@@@%%%#####%@@@@@@@@%%#**=--:.                      \n" +
        "                        :=+#%%@@@@@@@@@@%*+*#%%@@@%%**=--=*%%%@@@@%%##*+=-:.              .    .   \n" +
        "              .        . :=*#%@@@@@@@@#*=*%##@@@@@@#*=+##+.-+#%%%####*+=-::                    .   \n" +
        "            .    .       .:+*%%%%@%#*+-=+#@@%@@@@@@%#*@@%+-=:-+#####**+=:..       .        .       \n" +
        "  . ..            .      ..:=+****+=:-+###@@@@@@@@@@%#%%+=*#*=-=+****+=-:..              .         \n" +
        "               ..       . ---====::=*#%%%*=*#%@@@@@@#==:-+###*+-:=+++=---:..        ..            .\n" +
        "  .              .        :=+++++=+..*@@@%#=:-*%@@#=:..-*#%%#*=-+=+*+++==:.        .               \n" +
        "  .   .   .                :=+*#%%#-: . -+%%#+--=-:.:-+*#+-.   :#####*++=:                  .      \n" +
        "       .   .      .         :=*#%@@*.:.  .....   ..    .. . ...=#%%%#*+=-      .     . .       .   \n" +
        "  .                        . .-+#%%%-.:..   .. .      .... ..:.+%%%#*+=-              .          . \n" +
        "                  .          . :=*#%+......   .... .      .....*%%#*+=-    .       .         .     \n" +
        "                                 -*#%.......:..       ....  ...*%%#==:               .             \n" +
        ".                                 -*%.:=... ....:.::.. ..   ...#@%=-.       .            . ..      \n" +
        "                             . .   .**.+.... .      .-==+=  ...@%=:.                 .     .       \n" +
        " .                   .               -:.+..*%=..   .=##%%*..-.++::..        .         .    ..      \n" +
        "                        .            .:....%@@%..:..=@@@@*..: -::....  .                           \n" +
        "               . .    ..       .  .  .::...=%@@@....:@@@@=.. ..::::..                              \n" +
        "                         .          ..:---: -*##*.  .%%#= ....:::::....     .                 .  ..\n" +
        "    .                              ...:----.::-==. .=-:. ::..::::::.....                        .-+\n" +
        "         .  .            .      ..  ..:----.------.-===- :..:::::::.......    .     .       . .-=+*\n" +
        "                             ........:::---.------.====- :::::-:::::::::...........  ..:::::::-+**#\n" +
        "=====---::::.......   .     ....:::::::----.=====----==-.:::::::::::::::::::--::::::::-=======+*###\n" +
        "*######*++=====----::.     ...:::--:-------:=====----===.:---:::::-------======------=++++++***####\n" +
        "#%%%%%%%##******+++==-:......::---======---:======---===.:---:::---======+++++++====++*******######\n" +
        "%%%%%%%%%%#########**+=----::---===++++==-- -++=========.--------=++++++****+*+++==++******########\n" +
        "@@@@@@@@@%%%%%%##%%##**===-=====+++*****+===============:==---==++++**********++=++++*****#########\n" +
        "@@@@@@@@@@@@@%%%%######*+++++++***#######*+==+++=+++++++.=+==++******######**+++++++++***####%%####\n" +
        "@@@@@@@@@@@@@@@%%########**++**###%%%#%%%##**++++=+***++=*****##**###%%%###*++++++++++**###%%%%%###\n" +
        "@@@@@@@@@@@@@@@@%%#########***####%%%%%%%%###****+******:=**########%%%%##**++=+++++++**####%%%####\n" +
        "%%%%%%%%@@@@@@@@%%%##############%%%%@@%%%%%##*#***####*****########%%##***+++++++++++**####%%%####\n" +
        "###%%%%%%%@@@@@@@%%%######%#####%%%%%%@@@@@%%######%%%################*****++++++**+****###########\n" +
        "#####%%%%%%@@@@@@%%%%#####%%%%%%%%%%%@@@@@@@%%%%%%%%%%%%%#########**********++***********#########*\n" +
        "**####%%%%%%%%%%%%%%%%#####%%%%%%%%%%%@@@@@@@%%%%%%%%%%%%#############******************#########**\n" +
        "***####%%%%%%%%%%%%%%#%%%##%%%%%%%%%%%%%%%@@@%%%%%%%%%%%%######################*********####*******";

    @Override
    public void execute() {
        ClearTerminal.run();
        System.out.println(TextStyles.RED);

        System.out.println("[CONNECTING...]");
        Sleep.run(800);
        System.out.println("> Checking: CPU Temperature... OK");
        Sleep.run(800);
        System.out.println("> Checking: Memoria allocation... OK");
        Sleep.run(800);
        System.out.println("> Checking: Frontal lobe activity... OVERLOADED");
        Sleep.run(1500);
        System.out.println("> Warning: Synaptic interruption detected.");
        Sleep.run(1000);
        System.out.println("WhY cAN I fEeL blOOD in My MoUTh???");
        Sleep.run(2000);

        ClearTerminal.run();

        System.out.println(jumpscareArt);
        try { playJumpscare(150); } catch (Exception e) { e.printStackTrace(); }
        Sleep.run(100);
        ClearTerminal.run();
        Sleep.run(100);
        System.out.println(jumpscareArt);
        try { playJumpscare(350); } catch (Exception e) { e.printStackTrace(); }
        Sleep.run(300);
        ClearTerminal.run();

        System.out.println(TextStyles.RESET);
        Sleep.run(1000);
        ClearTerminal.run();
    }

   public static void playJumpscare(int durationMs) throws Exception {
    float sampleRate = 44100;
    int samples = (int)(sampleRate * durationMs / 1000);

    AudioFormat format = new AudioFormat(sampleRate, 16, 1, true, false);
    SourceDataLine line = AudioSystem.getSourceDataLine(format);
    line.open(format);
    line.start();

    byte[] buf = new byte[samples * 2];
    java.util.Random rng = new java.util.Random();

    for (int i = 0; i < samples; i++) {
        double t = (double) i / sampleRate;

        double noise = (rng.nextDouble() * 2 - 1); // white noise
        double scream = Math.sin(2 * Math.PI * 1800 * t)  // 1800 Hz
                      + Math.sin(2 * Math.PI * 2700 * t)  // 2700 Hz
                      + Math.sin(2 * Math.PI * 900 * t);  // 900 Hz

        double envelope = Math.pow(1.0 - (double) i / samples, 0.1);

        double mixed = (noise * 0.5 + scream * 0.5) * envelope;

        // Clamp
        mixed = Math.max(-1.0, Math.min(1.0, mixed));

        short sample = (short)(mixed * Short.MAX_VALUE);
        buf[i * 2]     = (byte)(sample & 0xFF);
        buf[i * 2 + 1] = (byte)((sample >> 8) & 0xFF);
    }

    line.write(buf, 0, buf.length);
    line.drain();
    line.close();
}
}