package DesignPatterns.CreationalPattern.PrototypeMethod;

public abstract class AbstractDocument implements Cloneable {

    protected String title;
    protected String content;
    protected String author;

    public AbstractDocument(String title, String content, String author) {
        this.title = title;
        this.content = content;
        this.author = author;
    }

    // Default clone method
    @Override
    protected AbstractDocument clone() throws CloneNotSupportedException {
        return (AbstractDocument) super.clone(); // shallow copy
    }

    @Override
    public String toString() {
        return "Document{title='" + title + "', content='" + content + "', author='" + author + "'}";
    }

    // setters
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
}
