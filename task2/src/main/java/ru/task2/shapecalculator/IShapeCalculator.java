package ru.task2.shapecalculator;

import ru.task2.model.AbstractShape;

public interface IShapeCalculator<T extends AbstractShape> {
    double calculateArea(T shape);
    double calculatePerimeter(T shape);
}
