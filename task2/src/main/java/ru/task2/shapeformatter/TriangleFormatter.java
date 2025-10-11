package ru.task2.shapeformatter;

import ru.task2.model.Triangle;
import ru.task2.shapecalculator.TriangleCalculator;

public class TriangleFormatter implements IShapeFormatter<Triangle> {
    private final TriangleCalculator calculator;

    public TriangleFormatter(TriangleCalculator calculator) {
        this.calculator = calculator;
    }

    @Override
    public String formatShape(Triangle triangle) {
        String name = triangle.getName();
        double sideA = triangle.getSideA();
        double sideB = triangle.getSideB();
        double sideC = triangle.getSideC();
        double area = calculator.calculateArea(triangle);
        double perimeter = calculator.calculatePerimeter(triangle);
        double angleA = calculator.calculateOppositeAngle(sideA, sideB, sideC);
        double angleB = calculator.calculateOppositeAngle(sideB, sideA, sideC);
        double angleC = calculator.calculateOppositeAngle(sideC, sideA, sideB);

        return String.format("""
                Название: %s
                Площадь: %.2f
                Периметр: %.2f
                Длина стороны A: %.2f противолежащий угол: %.2f
                Длина стороны B: %.2f противолежащий угол: %.2f
                Длина стороны C: %.2f противолежащий угол: %.2f
                """,
                name, area, perimeter, sideA, angleA, sideB, angleB, sideC, angleC
        );
    }
}
