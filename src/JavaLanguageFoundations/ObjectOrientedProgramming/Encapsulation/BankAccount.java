package JavaLanguageFoundations.ObjectOrientedProgramming.Encapsulation;

public class BankAccount {
    private double balance; // private = hidden

    public void deposit(double amount) {
        if(amount > 0) balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
