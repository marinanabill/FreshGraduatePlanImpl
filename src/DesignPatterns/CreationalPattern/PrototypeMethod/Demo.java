package DesignPatterns.CreationalPattern.PrototypeMethod;

public class Demo {
    public static void main(String[] args) {

        Report original = new Report("Annual Report", "Lots of content...", "Marina", 50);

        Report clone = original.clone();
        clone.setTitle("Cloned Annual Report");
        clone.setAuthor("Michael");

        System.out.println("Original: " + original);
        System.out.println("Clone:    " + clone);
    }
}
