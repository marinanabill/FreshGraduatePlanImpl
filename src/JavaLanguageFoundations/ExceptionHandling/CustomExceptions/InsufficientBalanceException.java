package JavaLanguageFoundations.ExceptionHandling.CustomExceptions;

public class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
