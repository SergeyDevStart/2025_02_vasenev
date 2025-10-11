package ru.task2.io;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class FileReaderTest {
    @Test
    void whenInvalidFileExtensionWhenThrows() {
        FileReader fileReader = new FileReader();
        assertThatThrownBy(() -> fileReader.readFile("shape.data"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Use file format");
    }

    @Test
    void whenFileNotFoundThenThrows() {
        FileReader fileReader = new FileReader();
        assertThatThrownBy(() -> fileReader.readFile("nonexistent.txt"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("File not found");
    }
}