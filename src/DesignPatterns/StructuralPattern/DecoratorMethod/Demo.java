package DesignPatterns.StructuralPattern.DecoratorMethod;

public class Demo {
    public static void main(String[] args) {
        Notifier notifier = new BasicNotifier();
        notifier = new EmailDecorator(notifier, "marina@gmail.com");
        notifier = new SmsDecorator(notifier, "123-456-7890");

        notifier.send("Hello, this is a notification!");
    }
}
