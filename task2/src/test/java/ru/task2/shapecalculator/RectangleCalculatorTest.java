package ru.task2.shapecalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Rectangle;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class RectangleCalculatorTest {
    Rectangle rectangle;
    double delta = 0.01;

    @BeforeEach
    void setUp() {
        rectangle = new Rectangle("RECTANGLE");
        rectangle.setHeight(4);
        rectangle.setWidth(6);
    }

    @Test
    void calculateArea() {
        assertThat(RectangleCalculator.calculateArea(rectangle)).isEqualTo(24);
    }

    @Test
    void calculatePerimeter() {
        assertThat(RectangleCalculator.calculatePerimeter(rectangle)).isEqualTo(20);
    }

    @Test
    void calculateDiagonal() {
        double expected = Math.sqrt(52);

        assertThat(RectangleCalculator.calculateDiagonal(rectangle.getHeight(), rectangle.getWidth()))
                .isCloseTo(expected, within(delta));
    }
}