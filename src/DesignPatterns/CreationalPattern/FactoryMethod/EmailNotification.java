package DesignPatterns.CreationalPattern.FactoryMethod;

public class EmailNotification extends Notification {

    @Override
    public void send(String message) { // Implement send method
        System.out.println("Sending EMAIL: " + message);   // Print email message
    }
}

