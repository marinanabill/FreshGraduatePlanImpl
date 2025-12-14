package MultithreadingAndConcurrency.ThreadLifecycle;

public class BlockedExample {
    private final Object lock = new Object();

    public void longTask() {
        synchronized (lock) {
            try {
                Thread.sleep(2000); // holds the lock for 2 seconds
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}
