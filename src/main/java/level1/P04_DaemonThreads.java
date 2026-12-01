package level1;

/**
 * Problem 4: Daemon threads
 *
 * Show that a JVM exits while a daemon thread is still running but waits for a non-daemon
 * one.
 */
public class P04_DaemonThreads {

    public static void main(String[] args) throws Exception {
       
        Runnable daemonTask = () -> {
            while (true) {
                System.out.println("Daemon thread is running...");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Runnable nondaemontask = () -> {
            for (int i = 0; i < 50; i++) {
                System.out.println("Non-daemon thread is running...");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };


        Thread daemonThread = new Thread(daemonTask);
        daemonThread.setDaemon(true);
        Thread nonDaemonThread = new Thread(nondaemontask);
        daemonThread.start();
        nonDaemonThread.start();

    }
}
