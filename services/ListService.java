package services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class ListService {
    private static final Path ASSETS_DIR = Paths.get("assets");

    public void listRecoverableFiles() {
        try {
            if (!Files.exists(ASSETS_DIR)) {
                System.out.println("No recoverable files found. The assets directory does not exist.");
                return;
            }

            List<String> files = Files.list(ASSETS_DIR)
                    .filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .sorted()
                    .collect(Collectors.toList());

            if (files.isEmpty()) {
                System.out.println("No recoverable files found.");
                return;
            }

            System.out.println("Recoverable files:");
            for (String file : files) {
                System.out.println("- " + file);
            }
        } catch (IOException e) {
            System.out.println("Could not list files: " + e.getMessage());
        }
    }
}
