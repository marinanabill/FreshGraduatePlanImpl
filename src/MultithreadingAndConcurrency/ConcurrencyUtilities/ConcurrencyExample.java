package MultithreadingAndConcurrency.ConcurrencyUtilities;

import java.util.concurrent.*;

public class ConcurrencyExample {

    public void executeTasks() throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<Integer> task = () -> { 
            System.out.println("Computing...");
            Thread.sleep(2000);
            return 42;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Task submitted... waiting for result.");

        // Blocks until task finishes
        Integer result = future.get(); 

        System.out.println("Result = " + result);

        executor.shutdown();
    }
}
