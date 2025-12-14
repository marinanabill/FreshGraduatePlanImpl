package SOLID_Principles.DependencyInversionPrinciple;

public class VisaPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Visa Payment: " + amount + " EGP");
    }
}
