package MultithreadingAndConcurrency.ConcurrentCollections;

public class Demo {
    public static void main(String[] args) throws InterruptedException {
        StockManager manager = new StockManager();

        manager.addProduct("Laptop", 100);

        Runnable buyerTask = () -> {
            for (int i = 0; i < 50; i++) {
                manager.buyProduct("Laptop", 1);
            }
        };

        Thread t1 = new Thread(buyerTask); 
        Thread t2 = new Thread(buyerTask);
        Thread t3 = new Thread(buyerTask);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Remaining stock: " + manager.getStock("Laptop"));
    }
}
