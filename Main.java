public class Main {

    public static void main(String[] args) throws InterruptedException {

        final int ITEM_COUNT = 5;

        // Create shared buffer
        SharedBuffer buffer = new SharedBuffer();

        // Create Producer and Consumer threads
        Thread producerThread =
                new Thread(new Producer(buffer, ITEM_COUNT), "Producer-Thread");

        Thread consumerThread =
                new Thread(new Consumer(buffer, ITEM_COUNT), "Consumer-Thread");

        System.out.println("=== Starting inter-thread communication demo ===");

        // Start both threads
        producerThread.start();
        consumerThread.start();

        // Wait for both threads to finish
        producerThread.join();
        consumerThread.join();

        System.out.println(
                "=== Demo complete: "
                + ITEM_COUNT
                + " items produced and consumed ==="
        );
    }
}