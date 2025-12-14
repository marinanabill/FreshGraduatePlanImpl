package SOLID_Principles.SingleResponsibilityPrinciple;

public class UserRegistrationService {

    private UserValidator validator;
    private UserRepository repository;
    private EmailService emailService;

    public UserRegistrationService(UserValidator validator,
                                   UserRepository repository,
                                   EmailService emailService) {
        this.validator = validator;
        this.repository = repository;
        this.emailService = emailService;
    }

    public void register(User user) {

        if (!validator.isValid(user)) {
            throw new IllegalArgumentException("Invalid user data");
        }

        repository.save(user);
        emailService.sendWelcomeEmail(user);
    }
}
