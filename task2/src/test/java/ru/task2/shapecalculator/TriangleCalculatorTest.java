package ru.task2.shapecalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Triangle;

import static org.assertj.core.api.Assertions.*;

class TriangleCalculatorTest {
    TriangleCalculator calc;
    Triangle triangle;
    double delta = 0.01;
    double sideA;
    double sideB;
    double sideC;

    @BeforeEach
    void setUp() {
        calc = new TriangleCalculator();
        triangle = new Triangle("TRIANGLE", 3, 4, 5);
        sideA = triangle.getSideA();
        sideB = triangle.getSideB();
        sideC = triangle.getSideC();
    }

    @Test
    void calculateArea() {
        assertThat(calc.calculateArea(triangle)).isEqualTo(6.0);
    }

    @Test
    void calculatePerimeter() {
        assertThat(calc.calculatePerimeter(triangle)).isEqualTo(12.0);
    }

    @Test
    void calculateAngleOppositeSideA() {
        double angleA = calc.calculateOppositeAngle(sideA, sideB, sideC);
        assertThat(angleA).isCloseTo(36.86, within(delta));
    }

    @Test
    void calculateAngleOppositeSideB() {
        double angleB = calc.calculateOppositeAngle(sideB, sideA, sideC);
        assertThat(angleB).isCloseTo(53.13, within(delta));
    }

    @Test
    void calculateAngleOppositeSideC() {
        double angleC = calc.calculateOppositeAngle(sideC, sideA, sideB);
        assertThat(angleC).isCloseTo(90.0, within(delta));
    }
}