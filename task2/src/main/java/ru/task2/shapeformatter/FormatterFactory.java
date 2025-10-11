package ru.task2.shapeformatter;

import ru.task2.ShapeCode;
import ru.task2.model.AbstractShape;
import ru.task2.shapecalculator.CircleCalculator;
import ru.task2.shapecalculator.RectangleCalculator;
import ru.task2.shapecalculator.TriangleCalculator;

public class FormatterFactory {
    @SuppressWarnings("unchecked")
    public static <T extends AbstractShape> IShapeFormatter<T> getFormatter(ShapeCode code) {
        return (IShapeFormatter<T>) switch (code) {
            case TRIANGLE -> new TriangleFormatter(new TriangleCalculator());
            case RECTANGLE -> new RectangleFormatter(new RectangleCalculator());
            case CIRCLE -> new CircleFormatter(new CircleCalculator());
        };
    }
}
