package com.example.UserService.advancethread;

import java.util.concurrent.locks.ReentrantLock;

public class StarvationExample {
    ReentrantLock lock = new ReentrantLock();

    public static void main(String[] args) {
        Runnable lowPriorityTask = () -> {
            try{

                for (int i = 0; i < 10; i++) {
                    System.out.println("thread-1" + ": " + i);
                }
            }
            finally {

            }

        };

        Runnable highPriorityTask = () -> {
            for (int i = 0; i < 10; i++) {
                System.out.println("Thread-2"+ ": " + i);
            }
        };

        Thread t1 = new Thread(lowPriorityTask);
        Thread t2 = new Thread(highPriorityTask);

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}
