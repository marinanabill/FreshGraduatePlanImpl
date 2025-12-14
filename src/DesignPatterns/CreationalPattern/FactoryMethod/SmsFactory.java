package DesignPatterns.CreationalPattern.FactoryMethod;

public class SmsFactory extends NotificationFactory {  // SmsFactory class extending NotificationFactory
    @Override
    public Notification createNotification() {  
        return new SmsNotification();  // Return SmsNotification instance   
    }

       public static void main(String[] args) {

        NotificationFactory factory;

        factory = new EmailFactory();
        Notification email = factory.createNotification();
        email.send("Welcome to our platform!");

        factory = new SmsFactory();
        Notification sms = factory.createNotification();
        sms.send("Your OTP is 1234.");
    }
}

