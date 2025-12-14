package SOLID_Principles.LiskovSubstitutionPrinciple;

public class Demo {

    public void test() {

        Notification email = new EmailNotification("System");
        Notification sms = new SMSNotification("System");
        Notification push = new PushNotification("System"); // LSP violation

        email.send("Hello Marina!");
        sms.send("Your code passed!");

        // LSP violation, unexpected exception
        push.send("This will break!");
    }
}
