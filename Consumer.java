public class Consumer implements Runnable {

    private final SharedBuffer buffer;
    private final int itemsToConsume;

    public Consumer(SharedBuffer buffer, int itemsToConsume) {
        this.buffer = buffer;
        this.itemsToConsume = itemsToConsume;
    }

    @Override
    public void run() {
        try {

            for (int i = 1; i <= itemsToConsume; i++) {

                int received = buffer.take();

                // Simulate time taken to process the item
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("[Consumer] Interrupted, stopping.");
        }
    }
}