package SOLID_Principles.DependencyInversionPrinciple;

public class PaymentService {

    private PaymentMethod paymentMethod;   // depends on abstraction

    // Dependency Inversion
    public PaymentService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void processPayment(double amount) {
        paymentMethod.pay(amount);
    }
}

