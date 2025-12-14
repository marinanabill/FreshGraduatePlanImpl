package DesignPatterns.BehavioralPattern.ObserverMethod;

public class EmailService implements OrderObserver {
    public void update(String status) {
        System.out.println("Email sent: Order is " + status);
    }
}
