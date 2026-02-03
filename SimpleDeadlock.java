public class SimpleDeadlock {
    public static void main(String[] args) {
        final Object lock1 = new Object();
        final Object lock2 = new Object();
        Runnable r1 = new Runnable() {
            public void run() {
                synchronized (lock1) {
                    System.out.println("Thread 1: locked lock1");
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("Thread 1: trying lock2");
                    synchronized (lock2) {
                        System.out.println("Thread 1: locked lock2");
                    }
                }
            }
        };
        Runnable r2 = new Runnable() {
            public void run() {
                synchronized (lock1) {
                    System.out.println("Thread 2: locked lock2");
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    System.out.println("Thread 2: trying lock1");
                    synchronized (lock2) {
                        System.out.println("Thread 2: locked lock1");
                    }
                }
            }
        };
        new Thread(r1).start();
        new Thread(r2).start();
    }
}