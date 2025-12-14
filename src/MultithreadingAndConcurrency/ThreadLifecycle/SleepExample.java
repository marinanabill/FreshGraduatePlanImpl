package MultithreadingAndConcurrency.ThreadLifecycle;

public class SleepExample implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread starting");
        try {
            Thread.sleep(1000); // sleep for 1 second
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore flag
        }
        System.out.println("Thread finishing");
    }
}
