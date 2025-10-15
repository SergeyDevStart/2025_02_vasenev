package ru.task2.shapeformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Circle;

import java.util.Locale;

import static org.assertj.core.api.Assertions.*;

class CircleFormatterTest {
    Circle circle;
    CircleFormatter formatter;

    @BeforeEach
    void setUp() {
        Locale.setDefault(Locale.US);
        circle = new Circle("CIRCLE");
        circle.setRadius(3);
        formatter = new CircleFormatter();
    }

    @Test
    void formatCircle() {
        String result = formatter.formatShape(circle);

        assertThat(result).contains("CIRCLE");
        assertThat(result).contains("28.27");
        assertThat(result).contains("18.85");
        assertThat(result).contains("6.00");
    }
}