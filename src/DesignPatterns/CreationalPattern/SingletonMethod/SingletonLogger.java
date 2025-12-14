package DesignPatterns.CreationalPattern.SingletonMethod;

public class SingletonLogger {

    // 1️⃣ Private static volatile instance → ensures visibility across threads
    private static volatile SingletonLogger instance;

    private String data;
    // 2️⃣ Private constructor → prevents external instantiation
    private SingletonLogger(String data) {
        this.data = data;
    }

    // 3️⃣ Public method to return the instance
    public static SingletonLogger getInstance(String data) {
        SingletonLogger tempData = instance; // local copy for thread safety
        if (instance == null) { // First check (no locking) - performance optimization
            synchronized (SingletonLogger.class) { // Only lock when needed
                if (instance == null) {  // Second check (with lock) - safety
                    instance = tempData = new SingletonLogger(data);
                }
            }
        }
        return tempData;
    }
}
