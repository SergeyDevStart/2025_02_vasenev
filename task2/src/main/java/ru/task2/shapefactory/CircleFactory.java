package ru.task2.shapefactory;

import ru.task2.ShapeCode;
import ru.task2.dto.ShapeDTO;
import ru.task2.dto.ShapeDTOValidator;
import ru.task2.model.Circle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CircleFactory implements IShapeFactory<Circle> {
    private static final Logger logger = LoggerFactory.getLogger(CircleFactory.class);

    @Override
    public Circle createShape(ShapeDTO dto) {
        try {
            ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid parameters for shape creation: {}", e.getMessage());
            System.exit(1);
        }

        Circle circle = new Circle(dto.getShapeName().toUpperCase());
        circle.setRadius(dto.getShapeParams().getFirst());
        return circle;
    }
}
