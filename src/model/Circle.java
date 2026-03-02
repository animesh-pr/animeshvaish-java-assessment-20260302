package model;

/**
 * Circle class implementing Shape interface.
 */
public class Circle implements Shape {

    private final double radius;

    /**
     * Constructor to initialize radius.
     *
     * @param radius radius of the circle
     */
    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive.");
        }
        this.radius = radius;
    }

    @Override                              // Calculate area using the formula A = πr²
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override                              //Calculate perimeter (circumference) using the formula C = 2πr
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override                             // Returns the name of the shape
    public String getName() {
        return "Circle";
    }
}