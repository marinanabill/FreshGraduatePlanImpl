package DesignPatterns.CreationalPattern.FactoryMethod;

public class EmailFactory extends NotificationFactory { // EmailFactory class extending NotificationFactory
    @Override
    public Notification createNotification() { // create EmailNotification object
        return new EmailNotification();  // Return EmailNotification instance
    }
}
