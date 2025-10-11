package ru.task2.shapeformatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Circle;
import ru.task2.shapecalculator.CircleCalculator;

import java.util.Locale;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

class CircleFormatterTest {
    Circle circle;
    CircleCalculator calculator;
    CircleFormatter formatter;

    @BeforeEach
    void setUp() {
        Locale.setDefault(Locale.US);
        circle = new Circle("CIRCLE");
        circle.setRadius(3);

        calculator = mock(CircleCalculator.class);

        when(calculator.calculateDiameter(3)).thenReturn(6.0);
        when(calculator.calculateArea(circle)).thenReturn(Math.PI * 9);
        when(calculator.calculatePerimeter(circle)).thenReturn(2 * Math.PI * 3);

        formatter = new CircleFormatter(calculator);
    }

    @Test
    void formatCircle() {
        String result = formatter.formatShape(circle);

        assertThat(result).contains("CIRCLE");
        assertThat(result).contains("28.27");
        assertThat(result).contains("18.85");
        assertThat(result).contains("6.00");

        verify(calculator).calculateDiameter(3);
        verify(calculator).calculateArea(circle);
        verify(calculator).calculatePerimeter(circle);
    }
}