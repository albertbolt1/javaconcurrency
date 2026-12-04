package level2.p05.a_sharing;

import level2.p05.a_sharing.S02_ConstructorInjection.ThreadTester;

/**
 * Problem 5.0.3: One Runnable, two threads
 *
 * Create ONE Runnable object that holds the counter as a field and give the same Runnable
 * to two Thread objects. Print the final value and the identityHashCode seen by each
 * thread.
 */
public class S03_OneRunnableTwoThreads {


    static class Counter {
        int value = 0;
    }

    static class TestThread implements Runnable {
        Counter counter = new Counter();

        public void run() {
            for (int i = 0; i < 10000; i++) {
                counter.value++;
            }
            System.out.println("Test: " + System.identityHashCode(counter));
        }

    }
    public static void main(String[] args) throws Exception {
       
        Runnable task = new TestThread();
        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);
        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + ((TestThread) task).counter.value);

    }
}
