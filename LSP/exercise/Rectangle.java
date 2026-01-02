package exercise;

/**
 * LSP Exercise - This code violates the Liskov Substitution Principle
 * 
 * Problem: Square extends Rectangle, but a Square cannot be substituted 
 * for a Rectangle in all cases. Setting width on a Square also changes 
 * height (and vice versa), which breaks the expected behavior of Rectangle.
 * 
 * The LSP states: "Objects of a superclass should be replaceable with 
 * objects of its subclasses without breaking the application."
 * 
 * Your task: Refactor this code to follow the Liskov Substitution Principle
 */

class Rectangle {
    protected int width;
    protected int height;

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

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getArea() {
        return width * height;
    }
}

// Square IS-A Rectangle? Not really! This violates LSP
class Square extends Rectangle {
    
    public Square(int side) {
        super(side, side);
    }

    // Problem: Setting width also sets height (unexpected behavior!)
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width;  // Forces height = width
    }

    // Problem: Setting height also sets width (unexpected behavior!)
    @Override
    public void setHeight(int height) {
        this.width = height;  // Forces width = height
        this.height = height;
    }
}

public class Main {
    
    // This method expects Rectangle behavior
    public static void increaseRectangleWidth(Rectangle rect) {
        int originalHeight = rect.getHeight();
        rect.setWidth(rect.getWidth() + 10);
        
        // This assertion should pass for any Rectangle
        // But it FAILS for Square! This is the LSP violation.
        if (rect.getHeight() != originalHeight) {
            System.out.println("LSP VIOLATION! Height changed unexpectedly!");
            System.out.println("Expected height: " + originalHeight);
            System.out.println("Actual height: " + rect.getHeight());
        }
    }

    public static void main(String[] args) {
        // Works correctly with Rectangle
        System.out.println("Testing with Rectangle:");
        Rectangle rect = new Rectangle(5, 10);
        System.out.println("Initial area: " + rect.getArea());
        increaseRectangleWidth(rect);
        System.out.println("Area after width increase: " + rect.getArea());
        
        System.out.println("\nTesting with Square:");
        // Fails with Square - LSP violation!
        Rectangle square = new Square(5);
        System.out.println("Initial area: " + square.getArea());
        increaseRectangleWidth(square);  // This will show LSP violation!
        System.out.println("Area after width increase: " + square.getArea());
    }
}
