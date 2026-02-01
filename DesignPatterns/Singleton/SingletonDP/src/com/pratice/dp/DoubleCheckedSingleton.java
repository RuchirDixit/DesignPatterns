package com.pratice.dp;

/**
 * Initialization:
 * - Lazy initialization.
 * - Instance is created only when first requested.
 * - volatile ensures visibility across threads.
 * - Synchronization happens only once during first initialization.
 */
public class DoubleCheckedSingleton {

    // volatile prevents instruction reordering and guarantees visibility so all threads see a fully constructed Singleton instance.
    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton() {}

    public static DoubleCheckedSingleton getInstance() {
        if (instance == null) {
            synchronized (DoubleCheckedSingleton.class) {
                if (instance == null) {
                    instance = new DoubleCheckedSingleton();
                }
            }
        }
        return instance;
    }
}

