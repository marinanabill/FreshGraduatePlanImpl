package ProgrammingBasics;

public class ShortCircuitDemo {

    public static boolean say(String msg) {
        System.out.println(msg);
        return true;
    }

    public static void run() {

        System.out.println("Using && (short-circuit)");
        boolean a = false && say("This does NOT execute");

        System.out.println("Using & (NO short-circuit)");
        boolean b = false & say("This WILL execute");
    }
}