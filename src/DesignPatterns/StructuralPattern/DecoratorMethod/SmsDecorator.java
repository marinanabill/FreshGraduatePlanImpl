package DesignPatterns.StructuralPattern.DecoratorMethod;

// Adds SMS behavior
public class SmsDecorator extends NotifierDecorator {

    private final String phone;

    public SmsDecorator(Notifier wrappee, String phone) {
        super(wrappee);
        this.phone = phone;
    }

    @Override
    public void send(String message) {
        super.send(message);               // delegate
        sendSms(message);                  // extra behavior
    }

    private void sendSms(String message) {
        System.out.println("Also sending SMS to " + phone + ": " + message);
    }
}
