package ru.task2.shapefactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.task2.ShapeCode;
import ru.task2.dto.ShapeDTO;
import ru.task2.dto.ShapeDTOValidator;
import ru.task2.model.Triangle;

public class TriangleFactory implements IShapeFactory<Triangle> {
    private static final Logger logger = LoggerFactory.getLogger(TriangleFactory.class);

    @Override
    public Triangle createShape(ShapeDTO dto) {
        try {
            ShapeDTOValidator.validateParams(dto, ShapeCode.TRIANGLE, 3);
        } catch (IllegalArgumentException e) {
            logger.error("Invalid parameters for shape creation: {}", e.getMessage());
            System.exit(1);
        }

        double a = dto.getShapeParams().get(0);
        double b = dto.getShapeParams().get(1);
        double c = dto.getShapeParams().get(2);

        if (!checkingInequalitySides(a, b, c)) {
            logger.error("a triangle with sides {}, {}, {} cannot exist.", a, b, c);
            System.exit(1);
        }

        return new Triangle(dto.getShapeName().toUpperCase(), a, b, c);
    }

    private boolean checkingInequalitySides(double a, double b, double c) {
        return a + b > c && a + c > b && b + c > a;
    }
}
