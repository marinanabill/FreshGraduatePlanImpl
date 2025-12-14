package DesignPatterns.BehavioralPattern.CommandMethod;

public class EditorButton {
    private Command command;

    public void click() {
        command.execute();
    }

    public void setCommand(Command command) {
        this.command = command;
    }
}
