package exercise;

/**
 * SRP Exercise - This class violates the Single Responsibility Principle
 * 
 * Problem: The Book class has multiple responsibilities:
 * 1. Managing book data (title, author, content)
 * 2. Printing the book content to console
 * 3. Saving the book to a file
 * 
 * Your task: Refactor this code to follow the Single Responsibility Principle
 */
public class Book {
    private String title;
    private String author;
    private String content;

    public Book(String title, String author, String content) {
        this.title = title;
        this.author = author;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    // Responsibility 1: Data Management (OK)
    
    // Responsibility 2: Printing (VIOLATES SRP!)
    public void printToConsole() {
        System.out.println("========================================");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("========================================");
        System.out.println(content);
        System.out.println("========================================");
    }

    // Responsibility 3: Persistence (VIOLATES SRP!)
    public void saveToFile(String filename) {
        try {
            java.io.FileWriter writer = new java.io.FileWriter(filename);
            writer.write("Title: " + title + "\n");
            writer.write("Author: " + author + "\n");
            writer.write("\n");
            writer.write(content);
            writer.close();
            System.out.println("Book saved to " + filename);
        } catch (java.io.IOException e) {
            System.out.println("Error saving book: " + e.getMessage());
        }
    }

    // Responsibility 4: HTML Generation (VIOLATES SRP!)
    public String toHtml() {
        return "<html><head><title>" + title + "</title></head>" +
               "<body><h1>" + title + "</h1>" +
               "<h2>By " + author + "</h2>" +
               "<p>" + content + "</p></body></html>";
    }
}

// Main class to test the Book
class Main {
    public static void main(String[] args) {
        Book book = new Book(
            "Clean Code",
            "Robert C. Martin",
            "A handbook of agile software craftsmanship..."
        );

        book.printToConsole();
        book.saveToFile("clean_code.txt");
        System.out.println(book.toHtml());
    }
}
