package ru.task2.shapeformatter;

import ru.task2.ShapeCode;
import ru.task2.model.AbstractShape;

public class FormatterFactory {
    @SuppressWarnings("unchecked")
    public static <T extends AbstractShape> IShapeFormatter<T> getFormatter(ShapeCode code) {
        return (IShapeFormatter<T>) switch (code) {
            case TRIANGLE -> new TriangleFormatter();
            case RECTANGLE -> new RectangleFormatter();
            case CIRCLE -> new CircleFormatter();
        };
    }
}
