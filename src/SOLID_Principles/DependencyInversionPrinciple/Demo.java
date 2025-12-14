package SOLID_Principles.DependencyInversionPrinciple;

public class Demo {
    public static void main(String[] args) {
        // Using Visa Payment Method
        PaymentMethod visaPayment = new VisaPayment();
        PaymentService paymentService1 = new PaymentService(visaPayment);
        paymentService1.processPayment(1500.0);

        // Using PayPal Payment Method
        PaymentMethod payPalPayment = new PayPalPayment();
        PaymentService paymentService2 = new PaymentService(payPalPayment);
        paymentService2.processPayment(2500.0);

        // Using Fawry Payment Method
        PaymentMethod fawryPayment = new FawryPayment();
        PaymentService paymentService3 = new PaymentService(fawryPayment);
        paymentService3.processPayment(3500.0);
    }
}
