package ru.task2.shapecalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Circle;

import static org.assertj.core.api.Assertions.*;

class CircleCalculatorTest {
    CircleCalculator calc;
    Circle circle;
    double delta = 0.01;

    @BeforeEach
    void setUp() {
        calc = new CircleCalculator();
        circle = new Circle("CIRCLE");
        circle.setRadius(3);
    }

    @Test
    void calculateDiameter() {
        assertThat(calc.calculateDiameter(circle.getRadius())).isEqualTo(6);
    }

    @Test
    void calculateArea() {
        assertThat(calc.calculateArea(circle)).isCloseTo(Math.PI * 9, within(delta));
    }

    @Test
    void calculatePerimeter() {
        assertThat(calc.calculatePerimeter(circle)).isCloseTo(2 * Math.PI * 3, within(delta));
    }
}