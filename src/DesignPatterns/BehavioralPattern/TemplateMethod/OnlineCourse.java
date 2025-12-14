package DesignPatterns.BehavioralPattern.TemplateMethod;

public class OnlineCourse extends Course {
    protected void deliverContent() {
        System.out.println("Delivering online videos");
    }

    protected void evaluateStudents() {
        System.out.println("Online quizzes");
    }
}

