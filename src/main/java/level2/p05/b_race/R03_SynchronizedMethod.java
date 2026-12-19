package level2.p05.b_race;

/**
 * Problem 5.3: synchronized method
 *
 * Make the increment a synchronized method on the shared counter object and show the
 * result is now always correct.
 */
public class R03_SynchronizedMethod {


   static class Counter {
        int value=0;

        synchronized void increment() {
            value++;
        }
    }

    public static void main(String[] args) throws Exception {

        for (int numThreads: new int[]{1,2,4,8}) {
            Counter counter = new Counter();
            Thread[] threads = new Thread[numThreads];
            for(int i=0;i<numThreads;i++) {
                threads[i] = new Thread(() -> {
                    for (int j = 0; j < 100_000; j++) {
                        counter.increment();
                    }
                });
            }

            for(int i=0;i<numThreads;i++) {
                threads[i].start();
            }

            for(int i=0;i<numThreads;i++) {
                threads[i].join();
            }

            System.out.println("Final value of counter with " + numThreads + " threads: " + counter.value);

        }

    }
}
