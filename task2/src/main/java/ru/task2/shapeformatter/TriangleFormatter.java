package ru.task2.shapeformatter;

import ru.task2.model.Triangle;
import ru.task2.shapecalculator.TriangleCalculator;

public class TriangleFormatter implements IShapeFormatter<Triangle> {
    @Override
    public String formatShape(Triangle triangle) {
        String name = triangle.getName();
        double sideA = triangle.getSideA();
        double sideB = triangle.getSideB();
        double sideC = triangle.getSideC();
        double area = TriangleCalculator.calculateArea(triangle);
        double perimeter = TriangleCalculator.calculatePerimeter(triangle);
        double angleA = TriangleCalculator.calculateOppositeAngle(sideA, sideB, sideC);
        double angleB = TriangleCalculator.calculateOppositeAngle(sideB, sideA, sideC);
        double angleC = TriangleCalculator.calculateOppositeAngle(sideC, sideA, sideB);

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
