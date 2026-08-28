public class Producer implements Runnable {

    private final SharedBuffer buffer;
    private final int itemsToProduce;

    public Producer(SharedBuffer buffer, int itemsToProduce) {
        this.buffer = buffer;
        this.itemsToProduce = itemsToProduce;
    }

    @Override
    public void run() {
        try {

            for (int i = 1; i <= itemsToProduce; i++) {

                buffer.put(i);

                // Simulate time taken to produce next item
                Thread.sleep(300);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("[Producer] Interrupted, stopping.");
        }
    }
}