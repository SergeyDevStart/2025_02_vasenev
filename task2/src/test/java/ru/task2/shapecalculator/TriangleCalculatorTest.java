package ru.task2.shapecalculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.model.Triangle;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class TriangleCalculatorTest {
    Triangle triangle;
    double delta = 0.01;
    double sideA;
    double sideB;
    double sideC;

    @BeforeEach
    void setUp() {
        triangle = new Triangle("TRIANGLE", 3, 4, 5);
        sideA = triangle.getSideA();
        sideB = triangle.getSideB();
        sideC = triangle.getSideC();
    }

    @Test
    void calculateArea() {
        assertThat(TriangleCalculator.calculateArea(triangle)).isEqualTo(6.0);
    }

    @Test
    void calculatePerimeter() {
        assertThat(TriangleCalculator.calculatePerimeter(triangle)).isEqualTo(12.0);
    }

    @Test
    void calculateAngleOppositeSideA() {
        double angleA = TriangleCalculator.calculateOppositeAngle(sideA, sideB, sideC);
        assertThat(angleA).isCloseTo(36.86, within(delta));
    }

    @Test
    void calculateAngleOppositeSideB() {
        double angleB = TriangleCalculator.calculateOppositeAngle(sideB, sideA, sideC);
        assertThat(angleB).isCloseTo(53.13, within(delta));
    }

    @Test
    void calculateAngleOppositeSideC() {
        double angleC = TriangleCalculator.calculateOppositeAngle(sideC, sideA, sideB);
        assertThat(angleC).isCloseTo(90.0, within(delta));
    }
}