package ru.task2.shapecalculator;

import ru.task2.model.Triangle;

public class TriangleCalculator implements IShapeCalculator<Triangle>, ITriangleCalculator {
    @Override
    public double calculateArea(Triangle triangle) {
        double a = triangle.getSideA();
        double b = triangle.getSideB();
        double c = triangle.getSideC();
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double calculatePerimeter(Triangle triangle) {
        return triangle.getSideA() + triangle.getSideB() + triangle.getSideC();
    }

    @Override
    public double calculateOppositeAngle(double opposite, double side1, double side2) {
        double cos = (side1 * side1 + side2 * side2 - opposite * opposite) / (2 * side1 * side2);
        cos = Math.max(-1.0, Math.min(1.0, cos));
        double angle =  Math.toDegrees(Math.acos(cos));
        return Math.round(angle * 100.0) / 100.0;
    }
}
