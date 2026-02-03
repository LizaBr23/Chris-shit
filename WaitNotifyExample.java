public class WaitNotifyExample {
    private static final Object lock = new Object();

    public static void main(String[] args) {
        Thread waiter = new Thread(new Runnable() {
            @Override
            public void run() {
                synchronized (lock) {
                    try {
                        System.out.println("Waiter: Waiting for notification...");
                        lock.wait(); // Releases the lock and waits
                        System.out.println("Waiter: Notified and resumed!");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        });

        Thread notifier = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(1000); // Simulate some work
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                synchronized (lock) {
                    System.out.println("Notifier: Sending notification...");
                    lock.notify(); // Wakes up one waiting thread
                }
            }
        });

        waiter.start();
        notifier.start();
    }
}
