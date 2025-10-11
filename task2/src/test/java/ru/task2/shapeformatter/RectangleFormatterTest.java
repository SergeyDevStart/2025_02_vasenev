package ru.task2.shapeformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Rectangle;
import ru.task2.shapecalculator.RectangleCalculator;

import java.util.Locale;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class RectangleFormatterTest {
    Rectangle rectangle;
    RectangleCalculator calculator;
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

        calculator = mock(RectangleCalculator.class);

        when(calculator.calculateArea(rectangle)).thenReturn(24.0);
        when(calculator.calculatePerimeter(rectangle)).thenReturn(20.0);
        when(calculator.calculateDiagonal(4, 6)).thenReturn(Math.sqrt(52));

        formatter = new RectangleFormatter(calculator);

        String result = formatter.formatShape(rectangle);

        assertThat(result).contains("RECTANGLE");
        assertThat(result).contains("24.00");
        assertThat(result).contains("20.00");
        assertThat(result).contains(String.format("%.2f", Math.sqrt(52)));

        verify(calculator).calculateArea(rectangle);
        verify(calculator).calculatePerimeter(rectangle);
        verify(calculator).calculateDiagonal(4, 6);
    }

    @Test
    void whenIsSquareFormatRectangle() {
        rectangle = new Rectangle("RECTANGLE");
        rectangle.setHeight(4);
        rectangle.setWidth(4);

        calculator = mock(RectangleCalculator.class);
        formatter = new RectangleFormatter(calculator);

        String result = formatter.formatShape(rectangle);

        assertThat(result).contains(String.format(
                "Фигура является квадратом со сторонами: %.2f и %.2f",
                4.0, 4.0
        ));
    }
}