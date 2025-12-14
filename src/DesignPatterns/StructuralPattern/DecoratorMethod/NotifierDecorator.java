package DesignPatterns.StructuralPattern.DecoratorMethod;

public abstract class NotifierDecorator implements Notifier {
    protected final Notifier wrappee;

    protected NotifierDecorator(Notifier wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void send(String message) {
        wrappee.send(message); // Delegating to the wrapped Notifier
    }
}
