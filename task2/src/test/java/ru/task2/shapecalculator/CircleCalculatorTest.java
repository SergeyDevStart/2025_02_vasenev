package ru.task2.shapecalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Circle;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class CircleCalculatorTest {
    Circle circle;
    double delta = 0.01;

    @BeforeEach
    void setUp() {
        circle = new Circle("CIRCLE");
        circle.setRadius(3);
    }

    @Test
    void calculateDiameter() {
        assertThat(CircleCalculator.calculateDiameter(circle.getRadius())).isEqualTo(6);
    }

    @Test
    void calculateArea() {
        assertThat(CircleCalculator.calculateArea(circle)).isCloseTo(Math.PI * 9, within(delta));
    }

    @Test
    void calculatePerimeter() {
        assertThat(CircleCalculator.calculatePerimeter(circle)).isCloseTo(2 * Math.PI * 3, within(delta));
    }
}