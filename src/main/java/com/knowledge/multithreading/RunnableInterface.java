package com.knowledge.multithreading;

public class RunnableInterface implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread is running...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Thread is completed...");
    }

    public static void main(String[] args) {
        RunnableInterface runnable = new RunnableInterface();
        Thread thread = new Thread(runnable);
        thread.start();
    }
}
