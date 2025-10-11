package ru.task2.shapefactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.task2.ShapeCode;
import ru.task2.dto.ShapeDTO;
import ru.task2.dto.ShapeDTOValidator;
import ru.task2.model.Rectangle;

public class RectangleFactory implements IShapeFactory<Rectangle> {
    private static final Logger logger = LoggerFactory.getLogger(RectangleFactory.class);

    @Override
    public Rectangle createShape(ShapeDTO dto) {
        try {
            ShapeDTOValidator.validateParams(dto, ShapeCode.RECTANGLE, 2);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid parameters for shape creation: {}", e.getMessage());
            System.exit(1);
        }

        Rectangle rectangle = new Rectangle(dto.getShapeName().toUpperCase());
        rectangle.setHeight(dto.getShapeParams().get(0));
        rectangle.setWidth(dto.getShapeParams().get(1));
        return rectangle;
    }
}
