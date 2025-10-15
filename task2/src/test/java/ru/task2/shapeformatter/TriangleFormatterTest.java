package ru.task2.shapeformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Triangle;

import java.util.Locale;

import static org.assertj.core.api.Assertions.*;

class TriangleFormatterTest {
    Triangle triangle;
    TriangleFormatter formatter;

    @BeforeEach
    void setUp() {
        Locale.setDefault(Locale.US);
        triangle = new Triangle("TRIANGLE", 3, 4, 5);
        formatter = new TriangleFormatter();
    }

    @Test
    void formatTriangle() {
        String result = formatter.formatShape(triangle);

        assertThat(result).contains("TRIANGLE");
        assertThat(result).contains("6.00");
        assertThat(result).contains("12.00");
        assertThat(result).contains("36.87");
    }
}