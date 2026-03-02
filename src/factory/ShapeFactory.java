package factory;

import enums.ShapeType;
import model.Circle;
import model.Rectangle;
import model.Shape;
import util.InputUtils;

import java.util.Scanner;

/**
 * Factory class to create Shape objects.
 */
public class ShapeFactory {

    public static Shape createShape(ShapeType type, Scanner scanner) {

        return switch (type) {

            case CIRCLE -> {
                double radius = InputUtils.readPositiveDouble(scanner, "Enter radius: ");
                yield new Circle(radius);
            }

            case RECTANGLE -> {
                double width = InputUtils.readPositiveDouble(scanner, "Enter width: ");
                double height = InputUtils.readPositiveDouble(scanner, "Enter height: ");
                yield new Rectangle(width, height);
            }
        };
    }
}