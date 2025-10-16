package ru.task2.shapeformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Rectangle;

import java.util.Locale;

import static org.assertj.core.api.Assertions.*;

class RectangleFormatterTest {
    Rectangle rectangle;
    RectangleFormatter formatter;

    @BeforeEach
    void setUp() {
        Locale.setDefault(Locale.US);
    }

    @Test
    void formatRectangle() {
        rectangle = new Rectangle("RECTANGLE");
        rectangle.setHeight(4);
        rectangle.setWidth(6);
        formatter = new RectangleFormatter();
        String result = formatter.formatShape(rectangle);
        assertThat(result).contains("RECTANGLE");
        assertThat(result).contains("24.00");
        assertThat(result).contains("20.00");
        assertThat(result).contains(String.format("%.2f", Math.sqrt(52)));
    }

    @Test
    void whenIsSquareFormatRectangle() {
        rectangle = new Rectangle("RECTANGLE");
        rectangle.setHeight(4);
        rectangle.setWidth(4);

        formatter = new RectangleFormatter();

        String result = formatter.formatShape(rectangle);

        assertThat(result).contains(String.format(
                "Фигура является квадратом со сторонами: %.2f и %.2f",
                4.0, 4.0
        ));
    }
}