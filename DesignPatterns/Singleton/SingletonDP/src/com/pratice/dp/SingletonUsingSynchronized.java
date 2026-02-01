package com.pratice.dp;

/**
 * Initialization:
 * - Instance is still lazily initialized.
 * - JVM loads the class first, but object is created only when getInstance() is called.
 * - Thread-safe due to synchronized method.
 * - Performance overhead because every call is synchronized.
 */
public class SingletonUsingSynchronized {
    private static SingletonUsingSynchronized instance;

    private SingletonUsingSynchronized() {}

    public static synchronized SingletonUsingSynchronized getInstance(){
        if (instance == null) {
            instance = new SingletonUsingSynchronized();
        }
        return instance;
    }
}
