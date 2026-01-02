package solution;

/**
 * LSP Solution - Refactored to follow the Liskov Substitution Principle
 * 
 * Instead of making Square extend Rectangle (which violates LSP),
 * we use a common interface or abstract class that both can implement
 * without breaking substitutability.
 * 
 * Key insight: A Square IS NOT a specialization of Rectangle in terms of
 * behavior (setters). They share only the concept of being shapes with area.
 */

// Common abstraction for all shapes
interface Shape {
    int getArea();
}

// More specific interface for quadrilaterals
interface Quadrilateral extends Shape {
    int getWidth();
    int getHeight();
}

// Rectangle is now independent
class Rectangle implements Quadrilateral {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

// Square is also independent - not a child of Rectangle
class Square implements Quadrilateral {
    private int side;

    public Square(int side) {
        this.side = side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    public int getSide() {
        return side;
    }

    @Override
    public int getWidth() {
        return side;
    }

    @Override
    public int getHeight() {
        return side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}

public class Main {
    
    // This method works with the Shape interface
    // It doesn't make assumptions about internal behavior
    public static void printArea(Shape shape) {
        System.out.println("Area: " + shape.getArea());
    }

    // If we need to modify dimensions, we work with specific types
    public static void increaseRectangleWidth(Rectangle rect) {
        rect.setWidth(rect.getWidth() + 10);
    }

    public static void increaseSquareSide(Square square) {
        square.setSide(square.getSide() + 10);
    }

    public static void main(String[] args) {
        // Rectangle
        System.out.println("Testing with Rectangle:");
        Rectangle rect = new Rectangle(5, 10);
        System.out.println("Initial area: " + rect.getArea());
        increaseRectangleWidth(rect);
        System.out.println("Area after width increase: " + rect.getArea());
        System.out.println("Width: " + rect.getWidth() + ", Height: " + rect.getHeight());
        
        // Square
        System.out.println("\nTesting with Square:");
        Square square = new Square(5);
        System.out.println("Initial area: " + square.getArea());
        increaseSquareSide(square);
        System.out.println("Area after side increase: " + square.getArea());
        System.out.println("Side: " + square.getSide());
        
        // Both can be used as Shape without issues
        System.out.println("\nPolymorphic usage through Shape interface:");
        Shape[] shapes = {new Rectangle(3, 4), new Square(5)};
        for (Shape shape : shapes) {
            printArea(shape);  // Works correctly for both!
        }
    }
}
