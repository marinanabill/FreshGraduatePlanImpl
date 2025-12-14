package DesignPatterns.CreationalPattern.PrototypeMethod;

public class DeepCopy {

    static class Author {
    String name;
    public Author(String name) {
         this.name = name; 
    }
    public Author(Author other) {
         this.name = other.name;
    } // copy constructor
}

static class Document {
    String title;
    Author author;

    public Document(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    // Deep copy using copy constructor
    public Document(Document other) {
        this.title = other.title;
        this.author = new Author(other.author);
    }
}

public class DeepCopyDemo {
    public static void main(String[] args) {
        Author author = new Author("Marina");
        Document original = new Document("Report", author);

        Document copy = new Document(original); // Deep copy
        copy.title = "Cloned Report";
        copy.author.name = "Michael"; // original unaffected

        System.out.println(original.title);       // Report
        System.out.println(original.author.name); // Marina (unchanged)
    }
}

}
