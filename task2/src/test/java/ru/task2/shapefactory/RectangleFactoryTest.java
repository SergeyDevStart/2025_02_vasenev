package ru.task2.shapefactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.dto.ShapeDTO;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.model.Rectangle;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class RectangleFactoryTest {
    RectangleFactory factory;
    ShapeDTO dto;

    @BeforeEach
    void setUp() {
        factory = new RectangleFactory();
        dto = new ShapeDTO("RECTANGLE", List.of(4.0, 6.0));
    }

    @Test
    void createValidRectangle() throws ErrorCreatingShapeException  {
        Rectangle rectangle = factory.createShape(dto);

        assertThat(rectangle.getName()).isEqualTo("RECTANGLE");
        assertThat(rectangle.getHeight()).isEqualTo(4.0);
        assertThat(rectangle.getWidth()).isEqualTo(6.0);
    }
}