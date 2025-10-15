package ru.task2.shapefactory;

import ru.task2.dto.ShapeDTO;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.model.AbstractShape;

public interface IShapeFactory<T extends AbstractShape> {
    T createShape(ShapeDTO dto) throws ErrorCreatingShapeException;
}
