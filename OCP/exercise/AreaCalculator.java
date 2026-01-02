package exercise;

/**
 * OCP Exercise - This code violates the Open-Closed Principle
 * 
 * Problem: The AreaCalculator class needs to be modified every time 
 * a new shape is added. The class is not closed for modification.
 * 
 * Currently supports: Rectangle, Circle
 * If we want to add Triangle, we must modify AreaCalculator!
 * 
 * Your task: Refactor this code to follow the Open-Closed Principle
 */

class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}

class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }
}

// This class violates OCP - it must be modified to add new shapes
public class AreaCalculator {
    
    public double calculateArea(Object shape) {
        double area = 0;
        
        if (shape instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) shape;
            area = rectangle.getWidth() * rectangle.getHeight();
        } 
        else if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            area = Math.PI * circle.getRadius() * circle.getRadius();
        }
        // To add a new shape like Triangle, we MUST modify this class!
        // else if (shape instanceof Triangle) {
        //     Triangle triangle = (Triangle) shape;
        //     area = 0.5 * triangle.getBase() * triangle.getHeight();
        // }
        
        return area;
    }
    
    public double calculateTotalArea(Object[] shapes) {
        double total = 0;
        for (Object shape : shapes) {
            total += calculateArea(shape);
        }
        return total;
    }
}

class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();
        
        Rectangle rect = new Rectangle(5, 10);
        Circle circle = new Circle(3);
        
        System.out.println("Rectangle area: " + calculator.calculateArea(rect));
        System.out.println("Circle area: " + calculator.calculateArea(circle));
        
        Object[] shapes = {rect, circle};
        System.out.println("Total area: " + calculator.calculateTotalArea(shapes));
    }
}
