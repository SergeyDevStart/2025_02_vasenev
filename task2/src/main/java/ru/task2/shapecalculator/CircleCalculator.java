package ru.task2.shapecalculator;

import ru.task2.model.Circle;

public class CircleCalculator {
    private CircleCalculator() {
    }

    public static double calculateDiameter(double radius) {
        return 2 * radius;
    }

    public static double calculateArea(Circle circle) {
        double radius = circle.getRadius();
        double area =  Math.PI * radius * radius;
        return Math.round(area * 100.0) / 100.0;
    }

    public static double calculatePerimeter(Circle circle) {
        double radius = circle.getRadius();
        double perimeter = 2 * Math.PI * radius;
        return Math.round(perimeter * 100.0) / 100.0;
    }
}
