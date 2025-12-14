package DesignPatterns.BehavioralPattern.ObserverMethod;

public class SmsService implements OrderObserver {
    public void update(String status) {
        System.out.println("SMS sent: Order is " + status);
    }
}
