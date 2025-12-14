package DesignPatterns.StructuralPattern.FacadeMethod;

public class HomeTheaterFacade {

    private DvdPlayer dvdPlayer;
    private SoundSystem soundSystem;
    private Lights lights;

    public HomeTheaterFacade(DvdPlayer dvdPlayer, SoundSystem soundSystem, Lights lights) {
        this.dvdPlayer = dvdPlayer;
        this.soundSystem = soundSystem;
        this.lights = lights;
    }

    public void watchMovie(String movie) {
        System.out.println("Preparing to watch a movie...");
        lights.dim(30);
        soundSystem.on();
        soundSystem.setVolume(50);
        dvdPlayer.on();
        dvdPlayer.play(movie);
    }

    public void endMovie() {
        System.out.println("Shutting the movie down...");
        dvdPlayer.off();
        soundSystem.off();
        lights.on();
    }
}
