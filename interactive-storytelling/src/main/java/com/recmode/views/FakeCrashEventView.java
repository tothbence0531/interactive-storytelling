package com.recmode.views;
import java.io.IOException;

public class FakeCrashEventView implements RandomEventView {

  private final int TERMINAL_COUNT = 30;

  @Override
  public void execute() {
    try {
            jumpscare();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Jumpscare interrupted", e);
        } catch (IOException e) {
            throw new RuntimeException("Jumpscare failed", e);
        }
  }
  
  private void jumpscare() throws IOException, InterruptedException {
    String cmd = buildScaryCommand();
    Process[] processes = new Process[TERMINAL_COUNT];

    for (int i = 0; i < TERMINAL_COUNT; i++) {
        processes[i] = getTerminalCommand(cmd).start();
        Thread.sleep(50);
    }
    Thread.sleep(3000);
    
    for (Process p : processes) {
        p.destroyForcibly();
    }
  }

  private ProcessBuilder getTerminalCommand(String command) {
    String os = System.getProperty("os.name").toLowerCase();

    if (os.contains("win")) {
        return getWindowsTerminal(command);
    } else if (os.contains("mac")) {
        return getMacTerminal(command);
    } else {
        return getLinuxTerminal(command);
    }
  }

    private ProcessBuilder getWindowsTerminal(String command) {
        // Windows Terminal (modern), cmd, PowerShell sorrendben
        String[][] terminals = {
            // Windows Terminal (wt.exe) - Win10/11 újabb verziókon
            {"wt.exe", "cmd", "/c", command + " & pause"},
            // Klasszik cmd
            {"cmd", "/c", "start", "cmd", "/k", command + " & timeout 3 & exit"},
            // PowerShell
            {"powershell", "-Command", "Start-Process cmd -ArgumentList '/k," + command + "'"}
        };

        for (String[] terminal : terminals) {
            if (isAvailable(terminal[0])) {
                return new ProcessBuilder(terminal);
            }
        }

        // cmd mindig elérhető Windowson, fallback
        return new ProcessBuilder("cmd", "/c", "start", "cmd", "/k", command);
    }

    private ProcessBuilder getMacTerminal(String command) {
        String[][] terminals = {
            // iTerm2
            {"osascript", "-e", "tell app \"iTerm\" to create window with default profile command \"bash -c '" + command + "'\""},
            // Beépített Terminal.app
            {"osascript", "-e", "tell app \"Terminal\" to do script \"" + command + "\""}
        };

        for (String[] terminal : terminals) {
            if (isAvailable(terminal[0])) {
                return new ProcessBuilder(terminal);
            }
        }

        return new ProcessBuilder("osascript", "-e", "tell app \"Terminal\" to do script \"" + command + "\"");
    }

    private ProcessBuilder getLinuxTerminal(String command) {
        String[][] terminals = {
            // GNOME
            {"gnome-terminal", "--", "bash", "-c", command + "; exec bash"},
            // KDE
            {"konsole", "--noclose", "-e", "bash", "-c", command},
            // XFCE
            {"xfce4-terminal", "--hold", "-e", "bash -c '" + command + "'"},
            // Lightweight-ek
            {"alacritty", "-e", "bash", "-c", command},
            {"kitty", "bash", "-c", command},
            {"tilix", "-e", "bash -c '" + command + "'"},
            {"terminator", "-e", "bash -c '" + command + "'"},
            {"urxvt", "-e", "bash", "-c", command},
            {"rxvt", "-e", "bash", "-c", command},
            {"xterm", "-hold", "-e", command},
            // Általános fallback
            {"x-terminal-emulator", "-e", "bash -c '" + command + "'"}
        };

        for (String[] terminal : terminals) {
            if (isAvailable(terminal[0])) {
                return new ProcessBuilder(terminal);
            }
        }

        throw new RuntimeException("Nem található terminál emulátor!");
    }

    private boolean isAvailable(String program) {
        String os = System.getProperty("os.name").toLowerCase();
        try {
            ProcessBuilder pb = os.contains("win")
                ? new ProcessBuilder("where", program)   // Windows: where
                : new ProcessBuilder("which", program);  // Linux/Mac: which
            pb.redirectErrorStream(true);
            return pb.start().waitFor() == 0;
        } catch (IOException | InterruptedException e) {
            return false;
        }
    }

    private String buildScaryCommand() {
        String os = System.getProperty("os.name").toLowerCase();
        
        if (os.contains("win")) {
            return buildWindowsScaryCommand();
        } else {
            return buildUnixScaryCommand();
        }
    }

    private String buildUnixScaryCommand() {
        // Véletlenszerű ijesztő karakterek
        String[] charSets = {
            "0123456789ABCDEF",                          // hex
            "!@#$%^&*()_+-=[]{}|;':\",./<>?",           // special
            "▓▒░█▄▀■□▪▫▬▲▼◄►↕↔",                       // block chars
            "ÿøßðæþ©®™ÐØÆ",                             // extended
            "01",                                        // binary
        };

        StringBuilder sb = new StringBuilder();
        sb.append("clear; ");
        sb.append("while true; do ");
        sb.append("printf '\\e[%d;%dH\\e[3%dm' $((RANDOM%24)) $((RANDOM%80)) $((RANDOM%8)); "); // random pozíció + szín
        sb.append("printf '%s' \"${chars:RANDOM%${#chars}:1}\"; ");
        sb.append("done &");
        
        // Egyszerűbb, biztosan működő verzió:
        return "clear; CHARS='0123456789ABCDEF!@#$%^&*▓▒░█↕↔►◄'; " +
              "while true; do " +
              "printf '\\e[%d;%dH\\e[3%dm%s' " +
              "\"$((RANDOM % 24))\" \"$((RANDOM % 80))\" \"$((RANDOM % 8))\" " +
              "\"${CHARS:$((RANDOM % ${#CHARS})):1}\"; " +
              "sleep 0.01; " +
              "done";
    }

    private String buildWindowsScaryCommand() {
        // Windows CMD-ben nincs printf, de van PowerShell
        return "powershell -Command \"" +
              "$chars = '0123456789ABCDEF!@#$%^&*'; " +
              "$w = $Host.UI.RawUI.WindowSize.Width; " +
              "$h = $Host.UI.RawUI.WindowSize.Height; " +
              "while($true) { " +
              "  $x = Get-Random -Max $w; " +
              "  $y = Get-Random -Max $h; " +
              "  $c = $chars[(Get-Random -Max $chars.Length)]; " +
              "  $colors = @('Red','Green','Yellow','Cyan','Magenta','White'); " +
              "  $col = $colors[(Get-Random -Max $colors.Length)]; " +
              "  [Console]::SetCursorPosition($x, $y); " +
              "  Write-Host $c -ForegroundColor $col -NoNewline; " +
              "  Start-Sleep -Milliseconds 10; " +
              "}\"";
    }
}