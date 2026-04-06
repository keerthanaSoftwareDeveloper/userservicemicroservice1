package com.example.UserService.advancethread;

class LivelockExample {
    static class Worker {
        boolean active = true;

        void work(Worker other) {
            while (active) {
                if (other.active) {
                    System.out.println(Thread.currentThread().getName() + ": Giving way...");
                    continue; // keep yielding
                }
                active = false;
                System.out.println(Thread.currentThread().getName() + ": Doing work");
            }
        }
    }

    public static void main(String[] args) {
        Worker w1 = new Worker();
        Worker w2 = new Worker();

        new Thread(() -> w1.work(w2), "Thread-1").start();
        new Thread(() -> w2.work(w1), "Thread-2").start();
    }
}
