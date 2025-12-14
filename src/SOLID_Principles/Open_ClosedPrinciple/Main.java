package SOLID_Principles.Open_ClosedPrinciple;

public class Main {
    public static void main(String[] args) {

        PaymentProcessor processor = new PaymentProcessor();

        PaymentMethod credit = new CreditCardPayment();
        PaymentMethod paypal = new PayPalPayment();

        processor.processPayment(credit, 250.0);
        processor.processPayment(paypal, 300.0);
    }
}
