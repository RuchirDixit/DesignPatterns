package com.pratice.dp;

/**
 * Initialization:
 * - The Singleton instance is NOT created during class loading.
 * - It is created lazily when getInstance() is called for the first time.
 * - NOT thread-safe: multiple threads can create multiple instances.
 */
public class SingletonLazyLoading {

    private static SingletonLazyLoading instance;

    private SingletonLazyLoading() {
        // private constructor
    }

    public static SingletonLazyLoading getInstance() {
        if (instance == null) {
            instance = new SingletonLazyLoading();
        }
        return instance;
    }
}
