package ru.task2.io;

import ru.task2.dto.ShapeDTO;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReader {
    public ShapeDTO readFile(String fileName) {
        ShapeDTO dto = new ShapeDTO();

        if (!fileName.matches("^[а-яА-Яa-zA-Z0-9_]+\\.txt$")) {
            throw new IllegalArgumentException(
                    String.format("Use file format: %s", "FILE_NAME.txt")
            );
        }

        Path filePath = Path.of(fileName);

        if (!Files.exists(filePath)) {
            throw new IllegalArgumentException("File not found: " + fileName);
        }

        try (var reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line.trim(), dto);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + fileName);
        }

        return dto;
    }

    private void processLine(String line, ShapeDTO dto) {
        if (line != null && !line.isBlank()) {
            if (line.matches("^[a-zA-Zа-яА-Я]+$")) {
                dto.setShapeName(line);
            } else if (line.matches("^[\\d\\s+\\-.eE]+$")) {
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

    }
}
