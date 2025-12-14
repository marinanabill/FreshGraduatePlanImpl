package SOLID_Principles.LiskovSubstitutionPrinciple;

public class EmailNotification extends BaseNotification implements Notification {

    public EmailNotification(String sender) {
        super(sender);
    }

    @Override
    public void send(String message) {
        System.out.println("EMAIL from " + sender + ": " + message);
    }
}
