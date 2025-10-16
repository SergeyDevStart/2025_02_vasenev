package ru.task2.shapeformatter;

import ru.task2.model.AbstractShape;

public interface IShapeFormatter<T extends AbstractShape> {
    String formatShape(T shape);
}
