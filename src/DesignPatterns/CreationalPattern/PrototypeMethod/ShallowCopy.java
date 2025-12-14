package DesignPatterns.CreationalPattern.PrototypeMethod;

public class ShallowCopy {

    static class Author {
      String name;

      public Author(String name) {
          this.name = name; 
      }
}

    static class Document implements Cloneable {
    String title;
    Author author;

    public Document(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    @Override
    protected Document clone() throws CloneNotSupportedException {
        return (Document) super.clone(); // Shallow copy
    }
}
    
    public class TestShallowCopy {
      public static void main(String[] args) throws CloneNotSupportedException {
        Author author = new Author("Marina");
        Document original = new Document("Report", author);

        Document copy = original.clone();
        copy.title = "Cloned Report"; // change title 
        copy.author.name = "Michael"; // affects original too!

        System.out.println(original.title);       // Report
        System.out.println(original.author.name); // Michael (changed!)
    }
   }
}   