import enums.ShapeType;
import factory.ShapeFactory;
import java.util.Scanner;
import model.Shape;

/**
 * Main class to run the Shape Calculator application.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Shape Calculator ===");

        while (true) {

            System.out.println("\nChoose a shape (CIRCLE / RECTANGLE) or type EXIT to quit:");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("EXIT")) {
                System.out.println("Exiting program. Goodbye!");
                break;
            }

            ShapeType shapeType = ShapeType.fromString(input);

            if (shapeType == null) {
                System.out.println("Invalid shape selection. Try again.");
                continue;
            }

            Shape shape = ShapeFactory.createShape(shapeType, scanner);

            System.out.println("\nShape: " + shape.getName());
            System.out.printf("Area: %.2f%n", shape.area());
            System.out.printf("Perimeter: %.2f%n", shape.perimeter());
        }

        scanner.close();
    }
}