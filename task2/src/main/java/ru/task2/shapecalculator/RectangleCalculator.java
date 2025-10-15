package ru.task2.shapecalculator;

import ru.task2.model.Rectangle;

public class RectangleCalculator {
    private RectangleCalculator() {
    }

    public static double calculateArea(Rectangle rectangle) {
        return rectangle.getHeight() * rectangle.getWidth();
    }

    public static double calculatePerimeter(Rectangle rectangle) {
        return 2 * (rectangle.getHeight() + rectangle.getWidth());
    }

    public static double calculateDiagonal(double height, double width) {
        double diagonal = Math.sqrt(height * height + width * width);
        return Math.round(diagonal * 100.0) / 100.0;
    }
}
