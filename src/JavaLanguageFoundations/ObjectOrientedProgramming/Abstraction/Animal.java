package JavaLanguageFoundations.ObjectOrientedProgramming.Abstraction;

abstract class Animal {
    abstract void sound();
    void sleep() {
        System.out.println("Sleeping...");
    }
}