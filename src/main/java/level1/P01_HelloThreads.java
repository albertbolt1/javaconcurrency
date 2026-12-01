package level1;

/**
 * Problem 1: Hello Threads
 *
 * Start 3 threads (via Thread subclass, Runnable, and a lambda) that each print
 * their name
 * and a number 1-5. Observe the interleaving.
 */
public class P01_HelloThreads {

    static class Thread1 extends Thread {

        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " -> " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    static class Thread2 implements Runnable {

        @Override
        public void run() {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " -> " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }

    }

    public static void main(String[] args) throws Exception {

        Thread thread1 = new Thread1();
        Runnable task2 = new Thread2();
        Runnable task3 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + " -> " + i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        thread1.start();
        new Thread(task2).start();
        new Thread(task3).start();
    

    }
}
