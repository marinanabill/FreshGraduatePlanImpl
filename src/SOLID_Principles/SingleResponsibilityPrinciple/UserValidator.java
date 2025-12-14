package SOLID_Principles.SingleResponsibilityPrinciple;

public class UserValidator {

    public boolean isValid(User user) {
        return user.getEmail() != null && user.getEmail().contains("@");
    }
}
