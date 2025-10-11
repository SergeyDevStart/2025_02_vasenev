package ru.task2.shapeformatter;

import ru.task2.model.Circle;
import ru.task2.shapecalculator.CircleCalculator;

public class CircleFormatter implements IShapeFormatter<Circle> {
    private final CircleCalculator calculator;

    public CircleFormatter(CircleCalculator calculator) {
        this.calculator = calculator;
    }

    @Override
    public String formatShape(Circle circle) {
        String name = circle.getName();
        double radius = circle.getRadius();
        double diameter = calculator.calculateDiameter(radius);
        double area = calculator.calculateArea(circle);
        double perimeter = calculator.calculatePerimeter(circle);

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
