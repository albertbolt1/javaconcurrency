package level2.p05.b_race;

/**
 * Problem 5.2: Why it breaks
 *
 * Run the broken shared counter from 5.1 with 1, 2, 4 and 8 threads (each incrementing
 * 100_000 times) and print the result for each. Write down in your own words the read /
 * add / write steps of counter++ and how updates get lost.
 */
public class R02_WhyItBreaks {



    static class Counter {
        int value=0;
    }

    public static void main(String[] args) throws Exception {

        for (int numThreads: new int[]{1,2,4,8}) {
            Counter counter = new Counter();
            Thread[] threads = new Thread[numThreads];

            for(int i=0;i<numThreads;i++) {
                threads[i] = new Thread(() -> {
                    for (int j = 0; j < 100_000; j++) {
                        counter.value++;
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
