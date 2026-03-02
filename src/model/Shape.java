package model;

/**
 * Shape interface defining common behavior for all shapes.
 */
public interface Shape {

    double area();   // Returns the area of the shape

    double perimeter();         //Returns the perimeter of the shape
    
    String getName();          // Returns the name of the shape
}