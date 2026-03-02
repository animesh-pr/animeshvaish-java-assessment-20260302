package util;

import java.util.Scanner;

/**
 * Utility class for handling safe numeric input.
 */
public final class InputUtils {

    private InputUtils() {
        // Prevent instantiation
    }

    public static double readPositiveDouble(Scanner scanner, String message) {

        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(scanner.nextLine());

                if (value <= 0) {
                    throw new IllegalArgumentException("Value must be positive.");
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid numeric value.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}