package DesignPatterns.CreationalPattern.PrototypeMethod;

public class Author {
    private String name;

    public Author(String name) {
        this.name = name;
    }

    public Author(Author other) {
        this.name = other.name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
