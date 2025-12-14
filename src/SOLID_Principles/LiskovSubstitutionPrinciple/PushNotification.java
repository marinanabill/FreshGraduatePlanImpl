package SOLID_Principles.LiskovSubstitutionPrinciple;
 
// This class violates the Liskov Substitution Principle
public class PushNotification extends BaseNotification implements Notification {

    public PushNotification(String sender) {
        super(sender);
    }

    @Override
    public void send(String message) {
        throw new UnsupportedOperationException("Push notifications are disabled!");
    }
}


