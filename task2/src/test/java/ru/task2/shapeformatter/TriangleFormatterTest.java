package ru.task2.shapeformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Triangle;
import ru.task2.shapecalculator.TriangleCalculator;

import java.util.Locale;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

class TriangleFormatterTest {
    Triangle triangle;
    TriangleCalculator calculator;
    TriangleFormatter formatter;

    @BeforeEach
    void setUp() {
        Locale.setDefault(Locale.US);
        triangle = new Triangle("TRIANGLE", 3, 4, 5);

        calculator = mock(TriangleCalculator.class);

        when(calculator.calculateArea(triangle)).thenReturn(6.0);
        when(calculator.calculatePerimeter(triangle)).thenReturn(12.0);
        when(calculator.calculateOppositeAngle(3, 4, 5)).thenReturn(36.87);

        formatter = new TriangleFormatter(calculator);
    }

    @Test
    void formatTriangle() {
        String result = formatter.formatShape(triangle);

        assertThat(result).contains("TRIANGLE");
        assertThat(result).contains("6.00");
        assertThat(result).contains("12.00");
        assertThat(result).contains("36.87");

        verify(calculator).calculateArea(triangle);
        verify(calculator).calculatePerimeter(triangle);
        verify(calculator).calculateOppositeAngle(3, 4, 5);
    }
}