package DesignPatterns.StructuralPattern.DecoratorMethod;

// Adds email behavior
public class EmailDecorator extends NotifierDecorator {

    private final String email;

    public EmailDecorator(Notifier wrappee, String email) {
        super(wrappee);
        this.email = email;
    }

    @Override
    public void send(String message) {
        super.send(message);                // delegate to wrapped notifier
        sendEmail(message);                 // extra behavior
    }

    private void sendEmail(String message) {
        System.out.println("Also sending EMAIL to " + email + ": " + message);
    }
}
