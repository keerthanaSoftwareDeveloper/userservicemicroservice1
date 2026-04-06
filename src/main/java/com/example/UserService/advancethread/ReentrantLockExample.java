package com.example.UserService.advancethread;

import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;

class Counter {
    private static int counter = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {

            try {
                lock.lock();
                counter++;
                System.out.println(Thread.currentThread().getName() + " -> " + counter);
            } finally {
                lock.unlock(); // unlock only if lock was acquired
            }
        }
//        else {
//            System.out.println(Thread.currentThread().getName() + " could not acquire lock");
//        }


}

public class ReentrantLockExample {

    public static void main(String[] args) {

        Counter counter = new Counter();

        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");

        t2.start();
        t1.start();
        ReentrantLockExample.reentrantLock();
    }

    private static void reentrantLock() {
        try {
            System.out.println("AAA");
            return;
        }
        catch (Exception e) {
            System.out.println("BBB");
        }
        finally {
            System.out.println("CCC");
        }
    }



}
