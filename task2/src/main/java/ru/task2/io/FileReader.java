package ru.task2.io;

import ru.task2.dto.ShapeDTO;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public class FileReader {
    public ShapeDTO readFile(String fileName) {
        ShapeDTO dto = new ShapeDTO();

        Path filePath = validatePath(fileName);

        try (var reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isBlank()) {
                    processLine(line, dto);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + fileName, e);
        }

        return dto;
    }

    private void processLine(String line, ShapeDTO dto) {
        if (line.matches("^[a-zA-Zа-яА-Я]+$")) {
            dto.setShapeName(line);
        } else {
            String[] tokens = line.split("\\s+");

            for (String token : tokens) {
                try {
                    dto.getShapeParams().add(Double.parseDouble(token));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Error reading token: " + token, e);
                }
            }

        }
    }

    private Path validatePath(String pathName) {
        Path validatedPath;
        try {
            validatedPath = Path.of(pathName);
        } catch (InvalidPathException e) {
            throw new IllegalArgumentException("Invalid file name: " + pathName, e);
        }
        if (!Files.exists(validatedPath)) {
            throw new IllegalArgumentException("File not found: " + pathName);
        }
        if (Files.isDirectory(validatedPath)) {
            throw new IllegalArgumentException("The path is a directory: " + pathName);
        }
        if (!Files.isReadable(validatedPath)) {
            throw new IllegalArgumentException("File is not readable: " + pathName);
        }
        return validatedPath;
    }
}
