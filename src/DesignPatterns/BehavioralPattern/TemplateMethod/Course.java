package DesignPatterns.BehavioralPattern.TemplateMethod;

public abstract class Course {

    public final void conductCourse() {
        prepareMaterial();
        deliverContent();
        evaluateStudents();
    }

    protected void prepareMaterial() {
        System.out.println("Preparing course materials");
    }

    protected abstract void deliverContent();
    protected abstract void evaluateStudents();
}
