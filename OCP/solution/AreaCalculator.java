package solution;

/**
 * OCP Solution - Refactored to follow the Open-Closed Principle
 * 
 * Now the code is:
 * - OPEN for extension: New shapes can be added by implementing Shape interface
 * - CLOSED for modification: AreaCalculator doesn't need to change
 * 
 * To add a new shape (e.g., Triangle), just create a new class
 * that implements Shape - no changes needed in existing code!
 */

// Abstraction - the key to OCP
interface Shape {
    double calculateArea();
}

// Concrete implementations - each shape calculates its own area
class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// New shape added WITHOUT modifying existing code!
class Triangle implements Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

// Another new shape - still no changes to AreaCalculator!
class Square implements Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double calculateArea() {
        return side * side;
    }
}

// AreaCalculator is now CLOSED for modification
public class AreaCalculator {
    
    public double calculateArea(Shape shape) {
        return shape.calculateArea();
    }
    
    public double calculateTotalArea(Shape[] shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.calculateArea();
        }
        return total;
    }
}

class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        
        Shape rect = new Rectangle(5, 10);
        Shape circle = new Circle(3);
        Shape triangle = new Triangle(4, 6);
        Shape square = new Square(5);
        
        System.out.println("Rectangle area: " + calculator.calculateArea(rect));
        System.out.println("Circle area: " + calculator.calculateArea(circle));
        System.out.println("Triangle area: " + calculator.calculateArea(triangle));
        System.out.println("Square area: " + calculator.calculateArea(square));
        
        Shape[] shapes = {rect, circle, triangle, square};
        System.out.println("Total area: " + calculator.calculateTotalArea(shapes));
    }
}
