package enums;

/**
 * Enum representing available shape types.
 */
public enum ShapeType {
    CIRCLE,
    RECTANGLE;

    /**
     * Convert user input safely to ShapeType.
     */
    public static ShapeType fromString(String input) {
        try {
            return ShapeType.valueOf(input.trim().toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }
}