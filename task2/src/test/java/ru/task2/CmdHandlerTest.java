package ru.task2;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.*;

class CmdHandlerTest {
    @Test
    void whenNoArgumentsThenThrows() {
        String[] args = {};

        assertThatThrownBy(() -> CmdHandler.process(args))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("No input parameters");
    }

    @Test
    void singleArgument() {
        String[] args = {"input.txt"};

        Map<String, String> result = CmdHandler.process(args);

        assertThat(result).containsEntry("in", "input.txt");
    }

    @Test
    void threeArgumentsWithFlag() {
        String[] args = {"input.txt", "-f", "output.txt"};

        Map<String, String> result = CmdHandler.process(args);

        assertThat(result).containsEntry("in", "input.txt")
                .containsEntry("out", "output.txt");
    }

    @Test
    void whenInvalidFlagThenThrows() {
        String[] args = {"input.txt", "-x", "output.txt"};

        assertThatThrownBy(() -> CmdHandler.process(args))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown argument");
    }


    @Test
    void whenInvalidNumberOfArgumentsThenThrows() {
        String[] args = {"a", "b", "c", "d"};

        assertThatThrownBy(() -> CmdHandler.process(args))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Usage: input.txt [-f output.txt]");
    }
}