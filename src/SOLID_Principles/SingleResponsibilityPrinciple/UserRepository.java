package SOLID_Principles.SingleResponsibilityPrinciple;

public class UserRepository {

    public void save(User user) {
        System.out.println("Saving user to database: " + user.getName());
    }
}
