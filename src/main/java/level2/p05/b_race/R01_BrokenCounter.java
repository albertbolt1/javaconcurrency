package level2.p05.b_race;

/**
 * Problem 5.1: Broken counter
 *
 * Purpose: see a race condition (lost updates) with your own eyes. Two threads
 * increment
 * ONE shared counter 100_000 times each without any locking. The expected total
 * is
 * 200_000, but the result is usually lower and different on every run, because
 * counter++
 * is three steps (read, add, write) and the threads overwrite each other's
 * updates.
 *
 * Task: run it 10 times and print the min and max of the results. Print the
 * shared counter
 * once (not a sum of per-thread values).
 *
 * The next sub-tasks (R02-R10) explain why it breaks and fix it in different
 * ways.
 */
public class R01_BrokenCounter extends Thread {

    static int temp;

    public void run() {
        for (int i = 0; i < 100_000; i++) {
            temp++;
        }
    }

    public static void main(String[] args) throws Exception {

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < 10; i++) {
            temp = 0; // Reset the shared counter
            R01_BrokenCounter thread1 = new R01_BrokenCounter();
            R01_BrokenCounter thread2 = new R01_BrokenCounter();

            thread1.start();
            thread2.start();

            thread1.join();
            thread2.join();

            System.out.println("Final value of temp: " + temp);
            min=Math.min(min, temp);
            max=Math.max(max, temp);
        }

        System.out.println("min=" + min + " max=" + max + " expected=200000");
    }
}
