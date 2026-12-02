// Practical 8: Threads using Runnable interface and Thread class
// Demonstrates setPriority(), getPriority(), start(), sleep() and join()

// Method 1: implementing Runnable interface
class RunnableDemo implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Runnable Thread: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Method 2: extending Thread class
class ThreadDemo extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread Class: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Practical_8 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new RunnableDemo());
        ThreadDemo t2 = new ThreadDemo();

        // Thread priorities
        t1.setPriority(Thread.MIN_PRIORITY);  // 1
        t2.setPriority(Thread.MAX_PRIORITY);  // 10
        System.out.println("Thread 1 Priority: " + t1.getPriority());
        System.out.println("Thread 2 Priority: " + t2.getPriority());

        t1.start();
        t2.start();

        // join(): main thread waits until t1 and t2 finish
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main Thread Completed");
    }
}
