package solution;

/**
 * SRP Solution - Refactored to follow the Single Responsibility Principle
 * 
 * The responsibilities have been separated into:
 * 1. Book class - Only manages book data
 * 2. BookPrinter class - Only handles printing
 * 3. BookPersistence class - Only handles saving/loading
 * 4. BookFormatter class - Only handles formatting (HTML, etc.)
 */

// Responsibility 1: Book data only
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
}

// Responsibility 2: Printing
class BookPrinter {
    public void printToConsole(Book book) {
        System.out.println("========================================");
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("========================================");
        System.out.println(book.getContent());
        System.out.println("========================================");
    }
}

// Responsibility 3: Persistence
class BookPersistence {
    public void saveToFile(Book book, String filename) {
        try {
            java.io.FileWriter writer = new java.io.FileWriter(filename);
            writer.write("Title: " + book.getTitle() + "\n");
            writer.write("Author: " + book.getAuthor() + "\n");
            writer.write("\n");
            writer.write(book.getContent());
            writer.close();
            System.out.println("Book saved to " + filename);
        } catch (java.io.IOException e) {
            System.out.println("Error saving book: " + e.getMessage());
        }
    }

    public Book loadFromFile(String filename) {
        // Implementation for loading a book from file
        throw new UnsupportedOperationException("Not implemented yet");
    }
}

// Responsibility 4: Formatting
class BookFormatter {
    public String toHtml(Book book) {
        return "<html><head><title>" + book.getTitle() + "</title></head>" +
               "<body><h1>" + book.getTitle() + "</h1>" +
               "<h2>By " + book.getAuthor() + "</h2>" +
               "<p>" + book.getContent() + "</p></body></html>";
    }

    public String toMarkdown(Book book) {
        return "# " + book.getTitle() + "\n\n" +
               "## By " + book.getAuthor() + "\n\n" +
               book.getContent();
    }
}

// Main class demonstrating usage
class Main {
    public static void main(String[] args) {
        // Create book (data only)
        Book book = new Book(
            "Clean Code",
            "Robert C. Martin",
            "A handbook of agile software craftsmanship..."
        );

        // Use separate classes for each responsibility
        BookPrinter printer = new BookPrinter();
        BookPersistence persistence = new BookPersistence();
        BookFormatter formatter = new BookFormatter();

        printer.printToConsole(book);
        persistence.saveToFile(book, "clean_code.txt");
        System.out.println(formatter.toHtml(book));
    }
}
