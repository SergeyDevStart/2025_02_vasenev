package ru.task2.shapecalculator;

import ru.task2.model.Rectangle;

public class RectangleCalculator implements IShapeCalculator<Rectangle>, IRectangleCalculator {
    @Override
    public double calculateArea(Rectangle rectangle) {
        return rectangle.getHeight() * rectangle.getWidth();
    }

    @Override
    public double calculatePerimeter(Rectangle rectangle) {
        return 2 * (rectangle.getHeight() + rectangle.getWidth());
    }

    @Override
    public double calculateDiagonal(double height, double width) {
        double diagonal = Math.sqrt(height * height + width * width);
        return Math.round(diagonal * 100.0) / 100.0;
    }
}
