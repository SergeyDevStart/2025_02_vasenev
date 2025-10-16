package ru.task2.dto;

import ru.task2.ShapeCode;

import java.util.List;

public class ShapeDTOValidator {
    public static void validateParams(ShapeDTO dto, ShapeCode code, int expectedCount) {
        if (dto == null) {
            throw new IllegalArgumentException("Validation failed: DTO is null");
        }

        List<Double> parametersToCheck = dto.getShapeParams();

        if (dto.getShapeName() == null || !ShapeCode.correspondsCode(code, dto.getShapeName())) {
            throw new IllegalArgumentException("Validation failed: Inappropriate body type");
        }

        if (parametersToCheck == null || parametersToCheck.size() != expectedCount) {
            throw new IllegalArgumentException("Validation failed: Incorrect number of parameters");
        }

        for (Double value : parametersToCheck) {
            if (value == null || value.isNaN() || value.isInfinite() || value <= 0) {
                throw new IllegalArgumentException("Validation failed: Incorrect parameter values");
            }
        }
    }
}
