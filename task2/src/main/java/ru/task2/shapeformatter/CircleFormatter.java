package ru.task2.shapeformatter;

import ru.task2.model.Circle;
import ru.task2.shapecalculator.CircleCalculator;

public class CircleFormatter implements IShapeFormatter<Circle> {
    @Override
    public String formatShape(Circle circle) {
        String name = circle.getName();
        double radius = circle.getRadius();
        double diameter = CircleCalculator.calculateDiameter(radius);
        double area = CircleCalculator.calculateArea(circle);
        double perimeter = CircleCalculator.calculatePerimeter(circle);

        return String.format("""
                Название: %s
                Площадь: %.2f
                Периметр: %.2f
                Радиус: %.2f
                Диаметр: %.2f
                """,
                name, area, perimeter, radius, diameter
        );
    }
}
