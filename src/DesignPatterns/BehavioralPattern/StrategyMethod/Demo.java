package DesignPatterns.BehavioralPattern.StrategyMethod;

public class Demo {
    
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        context.setStrategy(new CreditCardPayment());
        context.executePayment(100.0);

        context.setStrategy(new PayPalPayment());
        context.executePayment(200.0);
    }
}
