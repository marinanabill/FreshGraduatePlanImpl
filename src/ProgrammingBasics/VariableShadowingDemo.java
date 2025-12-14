package ProgrammingBasics;

public class VariableShadowingDemo {

    int number = 100;

    public String showShadowing() {
        int number = 50; // shadows class variable
        return "Method number: " + number + ", Class number: " + this.number; // use 'this' to refer to class variable
    }
}
