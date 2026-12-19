package level2.p05.a_sharing;

/**
 * Problem 5.0.9: Not shared: extends Thread with an instance field
 *
 * Make a class that extends Thread with an instance field counter and start two instances.
 * Show the counters are separate (this was the mistake in 5.1) and explain why.
 */
public class S09_ExtendsThreadNotShared {


    static class Counter {
        int counter=0;
    }

    static class CounterThread extends Thread {
        Counter counter;

        public CounterThread() {
            counter = new Counter();
        }       

        public void run() {
            for (int i = 0; i < 10000; i++) {
                counter.counter++;
            }
        }
    }
    public static void main(String[] args) throws Exception {

        CounterThread thread1 = new CounterThread();
        CounterThread thread2 = new CounterThread();

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("hash value of counter "+ System.identityHashCode(thread1.counter));
        System.out.println("hash value of counter " + System.identityHashCode(thread2.counter));
        System.out.println("Final value of counter in thread1: " + thread1.counter.counter);
        System.out.println("Final value of counter in thread2: " + thread2.counter.counter);
    }
}
