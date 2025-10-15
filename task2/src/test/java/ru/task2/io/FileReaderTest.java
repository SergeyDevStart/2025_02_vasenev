package ru.task2.io;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FileReaderTest {
    @TempDir
    Path tempDir;
    FileReader reader;
    
    @BeforeEach
    void setUp() {
        reader = new FileReader();
    }

    @Test
    void whenFileNotFoundThenThrows() {
        assertThatThrownBy(() -> reader.readFile("notFileExist.txt"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("File not found");
    }

    @Test
    void whenInvalidFileNameThenThrows() {
        assertThatThrownBy(() -> reader.readFile("inval*|id.txt"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid file name");
    }

    @Test
    void whenPathIsDirectoryThenThrows() throws IOException {
        Path dir = tempDir.resolve("dir");
        Files.createDirectory(dir);

        assertThatThrownBy(() -> reader.readFile(dir.toString()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("The path is a directory:");
    }

    @Test
    void whenFileContainsInvalidNumberThenThrows() throws IOException {
        Path file = tempDir.resolve("file.txt");
        Files.writeString(file, "CIRCLE\n3.0 abc 5");

        assertThatThrownBy(() -> reader.readFile(file.toString()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Error reading token");
    }
}