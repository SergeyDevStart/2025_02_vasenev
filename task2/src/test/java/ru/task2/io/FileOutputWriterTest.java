package ru.task2.io;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class FileOutputWriterTest {
    @Test
    void whenInvalidPathThenThrows() {
        FileOutputWriter output = new FileOutputWriter("\u0000illegal_path.txt");

        assertThatThrownBy(() -> output.write("data"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Invalid path");
    }
}