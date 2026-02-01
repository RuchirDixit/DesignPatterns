package com.pratice.dp;

public class Main {
    public static void main(String[] args) {

                // 1️⃣ Lazy Initialization Singleton
                SingletonLazyLoading lazy1 = SingletonLazyLoading.getInstance();
                SingletonLazyLoading lazy2 = SingletonLazyLoading.getInstance();
                System.out.println("LazySingleton same instance: " + (lazy1 == lazy2));

                // 2️⃣ Synchronized Method Singleton
                SingletonUsingSynchronized sync1 = SingletonUsingSynchronized.getInstance();
                SingletonUsingSynchronized sync2 = SingletonUsingSynchronized.getInstance();
                System.out.println("SynchronizedSingleton same instance: " + (sync1 == sync2));

                // 3️⃣ Double-Checked Locking Singleton
                DoubleCheckedSingleton dc1 = DoubleCheckedSingleton.getInstance();
                DoubleCheckedSingleton dc2 = DoubleCheckedSingleton.getInstance();
                System.out.println("DoubleCheckedSingleton same instance: " + (dc1 == dc2));

                // 4️⃣ Eager Initialization Singleton
                SingletonSimple eager1 = SingletonSimple.getInstance();
                SingletonSimple eager2 = SingletonSimple.getInstance();
                System.out.println("EagerSingleton same instance: " + (eager1 == eager2));

                // 5️⃣ Bill Pugh Singleton
                BillPughSingleton bp1 = BillPughSingleton.getInstance();
                BillPughSingleton bp2 = BillPughSingleton.getInstance();
                System.out.println("BillPughSingleton same instance: " + (bp1 == bp2));

            }
}