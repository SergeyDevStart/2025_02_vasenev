package ru.task2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.task2.dto.ShapeDTO;
import ru.task2.exception.ErrorCreatingShapeException;
import ru.task2.exception.FileOutputException;
import ru.task2.io.DataPrinter;
import ru.task2.io.FileReader;
import ru.task2.shapefactory.CreatorShapeFactory;
import ru.task2.shapeformatter.FormatterFactory;

import java.util.Map;

public class AppBuilder {
    private static final Logger logger = LoggerFactory.getLogger(AppBuilder.class);

    public static void run(String[] args) {
        try {
            Map<String, String> parsedArgs = CmdHandler.process(args);

            FileReader reader = new FileReader();
            DataPrinter printer = DataPrinter.createPrinter(parsedArgs);

            ShapeDTO shapeDto = reader.readFile(parsedArgs.get("in"));

            if (!ShapeCode.contains(shapeDto.getShapeName())) {
                logger.error("Unknown shape type: {}", shapeDto.getShapeName());
                System.exit(1);
            }

            ShapeCode code = ShapeCode.valueOf(shapeDto.getShapeName().toUpperCase());

            var shapeFactory = CreatorShapeFactory.getFactory(code);

            var shape = shapeFactory.createShape(shapeDto);

            var formatter = FormatterFactory.getFormatter(code);

            printer.print(formatter.formatShape(shape));
        } catch (ErrorCreatingShapeException e) {
            logger.error("Shape creation failed: {}", e.getShapeType());
            System.exit(1);
        } catch (IllegalArgumentException e) {
            logger.error("Input error: {}", e.getMessage());
            System.exit(1);
        } catch (FileOutputException e) {
            logger.error("File output error: {}", e.getMessage(), e);
            System.exit(1);
        } catch (RuntimeException e) {
            logger.error("Runtime error: {}", e.getMessage(), e);
            System.exit(1);
        } catch (Exception e) {
            logger.error("Unexpected error", e);
            System.exit(1);
        }
    }
}
