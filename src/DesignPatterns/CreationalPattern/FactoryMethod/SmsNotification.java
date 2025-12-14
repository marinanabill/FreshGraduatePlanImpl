package DesignPatterns.CreationalPattern.FactoryMethod;

public class SmsNotification extends Notification { // SmsNotification class extending Notification
    @Override
    public void send(String message) { // Implement send method
        System.out.println("Sending SMS: " + message);   // Print SMS message
    }
}
