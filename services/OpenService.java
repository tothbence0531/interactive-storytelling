package services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class OpenService {
    private static final Path ASSETS_DIR = Paths.get("assets").toAbsolutePath().normalize();

    public void openFile(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            System.out.println("Usage: open <file-name>");
            return;
        }

        Path target = ASSETS_DIR.resolve(fileName.trim()).normalize();
        if (!target.startsWith(ASSETS_DIR)) {
            System.out.println("Invalid file name.");
            return;
        }

        if (!Files.exists(target) || !Files.isRegularFile(target)) {
            System.out.println("File not found: " + fileName);
            return;
        }

        try {
            List<String> lines = Files.readAllLines(target);
            System.out.println("Opened file: " + target.getFileName());
            for (String line : lines) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not open file: " + e.getMessage());
        }
    }
}
