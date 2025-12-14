package SOLID_Principles.DependencyInversionPrinciple;

public class PayPalPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal Payment: " + amount + " EGP");
    }
}
