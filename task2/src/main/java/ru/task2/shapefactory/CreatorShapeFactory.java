package ru.task2.shapefactory;

import ru.task2.ShapeCode;
import ru.task2.model.AbstractShape;

public class CreatorShapeFactory {
    @SuppressWarnings("unchecked")
    public static <T extends AbstractShape> IShapeFactory<T> getFactory(ShapeCode code) {
        return (IShapeFactory<T>) switch (code) {
            case TRIANGLE -> new TriangleFactory();
            case RECTANGLE -> new RectangleFactory();
            case CIRCLE -> new CircleFactory();
        };
    }
}
