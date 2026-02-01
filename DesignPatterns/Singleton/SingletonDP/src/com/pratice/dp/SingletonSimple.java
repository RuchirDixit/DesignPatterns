package com.pratice.dp;

/**
 * Initialization:
 * - Instance is created eagerly during JVM class loading.
 * - Happens even if the instance is never used.
 * - Thread-safe because class loading is thread-safe in JVM.
 */
public class SingletonSimple {

    private static final SingletonSimple singletonSimpleInstance = new SingletonSimple();

    private SingletonSimple() {
        // empty private constructor to prevent instantiation
    }

    public static SingletonSimple getInstance(){
        return singletonSimpleInstance;
    }
}
