package level1;

/**
 * Problem 3: Interrupt
 *
 * Worker thread loops printing "working" every 200ms. Main interrupts it after
 * 1s; the
 * worker must exit cleanly.
 */
public class P03_Interrupt {

    public static void main(String[] args) throws Exception {

        Runnable task = () -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("working");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("Thread interrupted, exiting...");
                    break;
                }
            }
        };

        Thread workerThread = new Thread(task);
        workerThread.start();

        Thread.sleep(1000);
        workerThread.interrupt();
    }
}
