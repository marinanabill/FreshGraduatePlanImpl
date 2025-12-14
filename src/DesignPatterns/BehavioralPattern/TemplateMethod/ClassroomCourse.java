package DesignPatterns.BehavioralPattern.TemplateMethod;

public class ClassroomCourse extends Course {
    protected void deliverContent() {
        System.out.println("In-person lectures");
    }

    protected void evaluateStudents() {
        System.out.println("Written exams");
    }
}
