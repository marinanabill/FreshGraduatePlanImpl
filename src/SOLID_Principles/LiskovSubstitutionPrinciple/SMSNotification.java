package SOLID_Principles.LiskovSubstitutionPrinciple;

public class SMSNotification extends BaseNotification implements Notification {

    public SMSNotification(String sender) {
        super(sender);
    }

    @Override
    public void send(String message) {
        System.out.println("SMS from " + sender + ": " + message);
    }
}
