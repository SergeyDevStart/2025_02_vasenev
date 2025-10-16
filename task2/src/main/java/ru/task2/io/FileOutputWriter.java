package ru.task2.io;

import ru.task2.exception.FileOutputException;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileOutputWriter implements OutputWriter {
    private final String path;

    public FileOutputWriter(String path) {
        this.path = path;
    }

    @Override
    public void write(String data) {
        try {
            Path validPath = checkPathValidity();
            Path resolvedPath = resolveAndCreateDirectories(validPath);

            try (var writer = new PrintWriter(
                    Files.newBufferedWriter(
                            resolvedPath,
                            StandardCharsets.UTF_8,
                            StandardOpenOption.CREATE,
                            StandardOpenOption.TRUNCATE_EXISTING
                    ), true)) {
                writer.write(data);
            }

        } catch (IOException e) {
            throw new FileOutputException("Error writing to file: " + path, e);
        }
    }

    private Path resolveAndCreateDirectories(Path outputPath) {
        try {
            Path resolvePath = outputPath.isAbsolute() ?
                    outputPath :
                    Paths.get(System.getProperty("user.dir")).resolve(outputPath);
            if (resolvePath.getParent() != null) {
                Files.createDirectories(resolvePath.getParent());
            }
            return resolvePath;
        } catch (IOException e) {
            throw new FileOutputException("Error creating directory: " + outputPath, e);
        }
    }

    private Path checkPathValidity() {
        try {
            Path validPath = Path.of(path);
            if (Files.exists(validPath) && !Files.isRegularFile(validPath)) {
                throw new IllegalArgumentException("The path exists but is not a file: " + path);
            }
            return validPath;
        } catch (InvalidPathException e) {
            throw new IllegalArgumentException("Invalid path: " + path, e);
        }
    }
}
