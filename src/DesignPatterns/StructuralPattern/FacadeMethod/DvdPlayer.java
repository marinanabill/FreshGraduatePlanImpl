package DesignPatterns.StructuralPattern.FacadeMethod;

public class DvdPlayer {

    public void on() {
        System.out.println("DVD Player turned ON");
    }

    public void play(String movie) {
        System.out.println("Playing movie: " + movie);
    }

    public void off() {
        System.out.println("DVD Player turned OFF");
    }
}
