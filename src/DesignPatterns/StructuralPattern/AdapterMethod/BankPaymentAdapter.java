package DesignPatterns.StructuralPattern.AdapterMethod;

// Adapter implements Target and uses the Adaptee
public class BankPaymentAdapter implements PaymentProcessor { // Implementing the Target interface

    private final OldBankApi oldBankApi; 
    private final String accountNumber;

    public BankPaymentAdapter(OldBankApi api, String accountNumber) {
        this.oldBankApi = api;
        this.accountNumber = accountNumber;
    }

    @Override
    public void processPayment(double amount) {
        // Translate the call (NEW → OLD)
        oldBankApi.makeTransaction(accountNumber, amount); 
    }
}

