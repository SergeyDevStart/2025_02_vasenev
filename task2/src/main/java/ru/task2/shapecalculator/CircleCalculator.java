package ru.task2.shapecalculator;

import ru.task2.model.Circle;

public class CircleCalculator implements IShapeCalculator<Circle>, ICircleCalculator {
    @Override
    public double calculateDiameter(double radius) {
        return 2 * radius;
    }

    @Override
    public double calculateArea(Circle circle) {
        double radius = circle.getRadius();
        double area =  Math.PI * radius * radius;
        return Math.round(area * 100.0) / 100.0;
    }

    @Override
    public double calculatePerimeter(Circle circle) {
        double radius = circle.getRadius();
        double perimeter = 2 * Math.PI * radius;
        return Math.round(perimeter * 100.0) / 100.0;
    }
}
