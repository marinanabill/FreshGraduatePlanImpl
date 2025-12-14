package ProgrammingBasics;

public class ScopeDemo {

    int classValue = 100;

    public String showScope(int methodValue) {
        int blockValue = 10;
        return "Class: " + classValue + ", Method: " + methodValue + ", Block: " + blockValue;
    }
}
