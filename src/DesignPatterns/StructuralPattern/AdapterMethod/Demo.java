package DesignPatterns.StructuralPattern.AdapterMethod;

public class Demo {

    public static void main(String[] args) {

        // We create the adaptee
        OldBankApi legacyApi = new OldBankApi();

        // We wrap it inside the adapter
        PaymentProcessor processor = new BankPaymentAdapter(legacyApi, "ACC-987");

        // Now the client uses the ADAPTER, not the legacy API
        processor.processPayment(150.75);
    }
}
