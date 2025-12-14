package SOLID_Principles.Open_ClosedPrinciple;

public class PaymentProcessor {

    public void processPayment(PaymentMethod method, double amount) {
        method.pay(amount);
    }
}
