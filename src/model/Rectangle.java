package model;

/**
 * Rectangle class implementing Shape interface.
 */
public class Rectangle implements Shape {

    private final double width;
    private final double height;

    /**
     * Constructor to initialize width and height.
     *
     * @param width  width of rectangle
     * @param height height of rectangle
     */
    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and Height must be positive.");          // it validates that width & height are postive numbers
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {                           // Calculate area using the formula A = width * height
        return width * height;
    }

    @Override                                        // Calculate the perimeter using the formula P = 2 * (width + height)
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override                                       // Returns the name of the shape
    public String getName() {
        return "Rectangle";
    }
}