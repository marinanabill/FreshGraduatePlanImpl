package DesignPatterns.StructuralPattern.AdapterMethod;

// Adaptee
public class OldBankApi {

    public void makeTransaction(String accountNumber, double value) {
        System.out.println("OLD BANK API: Payment of $" + value + " sent to account " + accountNumber);
    }
}
