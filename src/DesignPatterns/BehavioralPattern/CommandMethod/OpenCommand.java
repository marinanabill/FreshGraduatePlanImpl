package DesignPatterns.BehavioralPattern.CommandMethod;

public class OpenCommand implements Command {
    private Document document;

    public OpenCommand(Document document) {
        this.document = document;
    }

    public void execute() {
        document.open();
    }
}
