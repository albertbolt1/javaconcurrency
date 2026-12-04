package level2.p05.a_sharing;

/**
 * Problem 5.0.2: Constructor injection
 *
 * Create one Counter object once and pass it to two Runnable objects through their
 * constructor. Both threads increment it 1000 times. Print the final value and the
 * identityHashCode seen by each thread.
 */
public class S02_ConstructorInjection {


    static class Counter {
        int countvalue = 0;
    }

    static class ThreadTester implements Runnable {
        Counter counter;

        ThreadTester(Counter counter) {
            this.counter = counter;
        }

        public void run() {
            for (int i = 0; i < 10000; i++) {
                counter.countvalue++;
            }
            System.out.println("Test1: " + System.identityHashCode(counter));
        }
    }


    public static void main(String[] args) throws Exception {
        
        Counter counter = new Counter();

        Thread thread1 = new Thread(new ThreadTester(counter));
        Thread thread2 = new Thread(new ThreadTester(counter));

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + counter.countvalue);
    }
}
