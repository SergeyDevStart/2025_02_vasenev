package ru.task2.shapefactory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.task2.dto.ShapeDTO;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.model.Circle;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class CircleFactoryTest {
    CircleFactory factory;
    ShapeDTO dto;

    @BeforeEach
    void setUp() {
        factory = new CircleFactory();
        dto = new ShapeDTO("CIRCLE", List.of(5.0));
    }

    @Test
    void createValidCircle() throws ErrorCreatingShapeException {
        Circle circle = factory.createShape(dto);

        assertThat(circle.getName()).isEqualTo("CIRCLE");
        assertThat(circle.getRadius()).isEqualTo(5.0);
    }
}