package SOLID_Principles.SingleResponsibilityPrinciple;

public class EmailService {

    public void sendWelcomeEmail(User user) {
        System.out.println("Sending welcome email to: " + user.getEmail());
    }
}
