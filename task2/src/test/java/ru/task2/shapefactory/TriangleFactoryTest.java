package ru.task2.shapefactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.dto.ShapeDTO;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.model.Triangle;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class TriangleFactoryTest {
    TriangleFactory factory;
    ShapeDTO dto;

    @BeforeEach
    void setUp() {
        factory = new TriangleFactory();
        dto = new ShapeDTO("TRIANGLE", List.of(3.0, 4.0, 5.0));
    }

    @Test
    void createValidTriangle() throws ErrorCreatingShapeException  {
        Triangle triangle = factory.createShape(dto);

        assertThat(triangle.getName()).isEqualTo("TRIANGLE");
        assertThat(triangle.getSideA()).isEqualTo(3.0);
        assertThat(triangle.getSideB()).isEqualTo(4.0);
        assertThat(triangle.getSideC()).isEqualTo(5.0);
    }
}