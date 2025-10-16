package ru.task2.dto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.ShapeCode;

import static org.assertj.core.api.Assertions.*;

class ShapeDTOValidatorTest {
    ShapeDTO dto;

    @BeforeEach
    void setUp() {
        dto = new ShapeDTO();
    }

    @Test
    void whenNullDtoThenThrows() {
        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(null, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("DTO is null");
    }

    @Test
    void whenInvalidShapeNameThrows() {
        dto.setShapeName("RECTANGLE");
        dto.getShapeParams().add(5.0);

        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Inappropriate body type");
    }

    @Test
    void whenInvalidParamsCountThenThrows() {
        dto.setShapeName("CIRCLE");
        dto.getShapeParams().add(5.0);
        dto.getShapeParams().add(3.0);

        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Incorrect number of parameters");
    }

    @Test
    void whenNegativeParamValueThenThrows() {
        dto.setShapeName("CIRCLE");
        dto.getShapeParams().add(-5.0);

        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Incorrect parameter values");
    }

    @Test
    void whenZeroParamValueThenThrows() {
        dto.setShapeName("CIRCLE");
        dto.getShapeParams().add(0.0);

        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Incorrect parameter values");
    }

    @Test
    void whenNaNParamValueThenThrows() {
        dto.setShapeName("CIRCLE");
        dto.getShapeParams().add(Double.NaN);

        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Incorrect parameter values");
    }

    @Test
    void whenInfiniteParamValueThenThrows() {
        dto.setShapeName("CIRCLE");
        dto.getShapeParams().add(Double.POSITIVE_INFINITY);

        assertThatThrownBy(() -> ShapeDTOValidator.validateParams(dto, ShapeCode.CIRCLE, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Incorrect parameter values");
    }
}