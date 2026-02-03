import java.util.Random;

public class NonDeterministicThreadExample {

    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();

        Thread thread1 = new Thread(new Worker(sharedResource, "Thread 1"));
        Thread thread2 = new Thread(new Worker(sharedResource, "Thread 2"));

        thread1.start();
        thread2.start();
    }
}

class SharedResource {
    private int counter = 0;

    public void increment() {
        int temp = counter;
        // Simulate some non-atomic operation
        try {
            Thread.sleep(new Random().nextInt(50));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        counter = temp + 1;
        System.out.println(Thread.currentThread().getName() + " - Counter: " + counter);
    }
}

class Worker implements Runnable {
    private SharedResource sharedResource;
    private String threadName;

    public Worker(SharedResource sharedResource, String threadName) {
        this.sharedResource = sharedResource;
        this.threadName = threadName;
    }

    @Override
    public void run() {
        for (int i = 0; i < 50; i++) {
            sharedResource.increment();
        }
    }
}