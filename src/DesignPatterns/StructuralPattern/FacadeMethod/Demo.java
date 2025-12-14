package DesignPatterns.StructuralPattern.FacadeMethod;

public class Demo {

    public static void main(String[] args) {

        DvdPlayer dvd = new DvdPlayer();
        SoundSystem sound = new SoundSystem();
        Lights lights = new Lights();

        HomeTheaterFacade facade = new HomeTheaterFacade(dvd, sound, lights);

        facade.watchMovie("Inception");
        System.out.println();
        facade.endMovie();

        //Output:
        //Preparing to watch a movie...
        // Lights dimmed to 30%
        // Sound System ON
        // Sound volume set to: 50
        // DVD Player turned ON
        // Playing movie: Inception
        // Shutting the movie down...
        // DVD Player turned OFF
        // Sound System OFF
        // Lights ON at full brightness
    }
}
