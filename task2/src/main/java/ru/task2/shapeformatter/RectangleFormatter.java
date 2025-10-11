package ru.task2.shapeformatter;

import ru.task2.model.Rectangle;
import ru.task2.shapecalculator.RectangleCalculator;

public class RectangleFormatter implements IShapeFormatter<Rectangle> {
    private final RectangleCalculator calculator;

    public RectangleFormatter(RectangleCalculator calculator) {
        this.calculator = calculator;
    }

    @Override
    public String formatShape(Rectangle rectangle) {
        String name = rectangle.getName();
        double height = rectangle.getHeight();
        double width = rectangle.getWidth();
        double largerSide = Math.max(height, width);
        double smallerSide = Math.min(height, width);
        boolean isSquare = largerSide == smallerSide;
        double area = calculator.calculateArea(rectangle);
        double perimeter = calculator.calculatePerimeter(rectangle);
        double diagonal = calculator.calculateDiagonal(height, width);

        String base = String.format("""
        Название: %s
        Площадь: %.2f
        Периметр: %.2f
        Диагональ: %.2f
        """, name, area, perimeter, diagonal
        );

        String sidesInfo;
        if (!isSquare) {
            sidesInfo = String.format("""
                    Размер длинной стороны: %.2f
                    Размер короткой стороны: %.2f
                    """, largerSide, smallerSide
            );
        } else {
            sidesInfo = String.format(
                    "Фигура является квадратом со сторонами: %.2f и %.2f",
                    height, width);
        }

        return base + sidesInfo;
    }
}
