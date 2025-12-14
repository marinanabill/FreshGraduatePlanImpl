package MultithreadingAndConcurrency.ThreadLifecycle;

public class WaitNotifyExample {
    private final Object lock = new Object();

    public void waitingThread() throws InterruptedException {
        synchronized (lock) {
            System.out.println("Thread waiting");
            lock.wait(); // releases lock and waits to be notified
            System.out.println("Thread resumed");
        }
    }

    public void notifyingThread() {
        synchronized (lock) {
            lock.notify(); // wakes one waiting thread
        }
    }
}
