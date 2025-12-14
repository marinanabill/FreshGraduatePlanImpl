package DesignPatterns.CreationalPattern.PrototypeMethod;

public class Report extends AbstractDocument {

    private int numberOfPages;

    public Report(String title, String content, String author, int numberOfPages) {
        super(title, content, author);
        this.numberOfPages = numberOfPages;
    }

    // Override clone to include numberOfPages
    @Override
    public Report clone() {
        return new Report(this.title, this.content, this.author, this.numberOfPages);
    }

    @Override
    public String toString() {
        return "Report{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", author='" + author + '\'' +
                ", numberOfPages=" + numberOfPages +
                '}';
    }
}
