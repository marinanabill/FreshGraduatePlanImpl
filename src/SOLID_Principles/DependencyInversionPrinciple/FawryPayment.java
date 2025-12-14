package SOLID_Principles.DependencyInversionPrinciple;

public class FawryPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Fawry Payment: " + amount + " EGP");
    }
}
