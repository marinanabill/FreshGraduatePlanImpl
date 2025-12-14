package SOLID_Principles.Open_ClosedPrinciple;

public interface PaymentMethod { // OCP: Open for extension, closed for modification
    void pay(double amount);
}
