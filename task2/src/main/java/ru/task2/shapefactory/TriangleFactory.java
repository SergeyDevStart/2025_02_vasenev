package ru.task2.shapefactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.task2.ShapeCode;
import ru.task2.dto.ShapeDTO;
import ru.task2.dto.ShapeDTOValidator;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.model.Triangle;

public class TriangleFactory implements IShapeFactory<Triangle> {
    private static final Logger logger = LoggerFactory.getLogger(TriangleFactory.class);

    @Override
    public Triangle createShape(ShapeDTO dto) throws ErrorCreatingShapeException {
        String shapeType = ShapeCode.TRIANGLE.name();

        try {
            ShapeDTOValidator.validateParams(dto, ShapeCode.TRIANGLE, 3);
            double a = dto.getShapeParams().get(0);
            double b = dto.getShapeParams().get(1);
            double c = dto.getShapeParams().get(2);

            if (!checkingInequalitySides(a, b, c)) {
                logger.error("a triangle with sides {}, {}, {} cannot exist.", a, b, c);
                System.exit(1);
            }
            return new Triangle(shapeType, a, b, c);

        } catch (IllegalArgumentException e) {
            logger.error("Failed to create shape [{}]: {}", shapeType, e.getMessage());
            throw new ErrorCreatingShapeException(shapeType, e.getMessage());
        }
    }

    private boolean checkingInequalitySides(double a, double b, double c) {
        return a + b > c && a + c > b && b + c > a;
    }
}
