package ru.task2.shapefactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.task2.ShapeCode;
import ru.task2.dto.ShapeDTO;
import ru.task2.dto.ShapeDTOValidator;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.model.Rectangle;

public class RectangleFactory implements IShapeFactory<Rectangle> {
    private static final Logger logger = LoggerFactory.getLogger(RectangleFactory.class);

    @Override
    public Rectangle createShape(ShapeDTO dto) throws ErrorCreatingShapeException {
        String shapeType = ShapeCode.RECTANGLE.name();

        try {
            ShapeDTOValidator.validateParams(dto, ShapeCode.RECTANGLE, 2);
            Rectangle rectangle = new Rectangle(shapeType);
            rectangle.setHeight(dto.getShapeParams().get(0));
            rectangle.setWidth(dto.getShapeParams().get(1));
            return rectangle;
        } catch (IllegalArgumentException e) {
            logger.error("Failed to create shape [{}]: {}", shapeType, e.getMessage());
            throw new ErrorCreatingShapeException(shapeType, e.getMessage());
        }
    }
}
