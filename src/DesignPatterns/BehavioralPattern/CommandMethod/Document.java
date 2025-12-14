package DesignPatterns.BehavioralPattern.CommandMethod;

public class Document {
    public void open() {
        System.out.println("Document opened");
    }

    public void save() {
        System.out.println("Document saved");
    }

    public void print() {
        System.out.println("Document printed");
    }
}
