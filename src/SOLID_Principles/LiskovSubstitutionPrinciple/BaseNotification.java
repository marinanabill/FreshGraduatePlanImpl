package SOLID_Principles.LiskovSubstitutionPrinciple;

public abstract class BaseNotification {
    protected String sender;

    public BaseNotification(String sender) {
        this.sender = sender;
    }

    public String getSender() {
        return sender;
    }
}
