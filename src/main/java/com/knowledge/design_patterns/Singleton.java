package com.knowledge.design_patterns;
// Singleton Design Pattern
// One Object -> Global access
// double locking mechanism
public class Singleton {
    private static Singleton instance;

    private Singleton() {}

    private static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) {
        Singleton singleton = Singleton.getInstance();
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();

        if (singleton == singleton1) {
            System.out.println("same object:");
        }


    }

}
