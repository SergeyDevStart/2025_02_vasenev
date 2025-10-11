package ru.task2.shapecalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Rectangle;

import static org.assertj.core.api.Assertions.*;

class RectangleCalculatorTest {
    RectangleCalculator calc;
    Rectangle rectangle;
    double delta = 0.01;

    @BeforeEach
    void setUp() {
        calc = new RectangleCalculator();
        rectangle = new Rectangle("RECTANGLE");
        rectangle.setHeight(4);
        rectangle.setWidth(6);
    }

    @Test
    void calculateArea() {
        assertThat(calc.calculateArea(rectangle)).isEqualTo(24);
    }

    @Test
    void calculatePerimeter() {
        assertThat(calc.calculatePerimeter(rectangle)).isEqualTo(20);
    }

    @Test
    void calculateDiagonal() {
        double expected = Math.sqrt(52);

        assertThat(calc.calculateDiagonal(rectangle.getHeight(), rectangle.getWidth()))
                .isCloseTo(expected, within(delta));
    }
}