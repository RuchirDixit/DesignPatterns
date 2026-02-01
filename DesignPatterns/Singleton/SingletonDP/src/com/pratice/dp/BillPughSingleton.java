package com.pratice.dp;

/**
 * Initialization:
 * - Outer class is loaded first, but instance is NOT created.
 * - SingletonHelper class is loaded ONLY when getInstance() is called.
 * - JVM guarantees thread-safe class loading.
 * - No synchronization overhead.
 */
public class BillPughSingleton {

    private BillPughSingleton() {}

    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE =
                new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

