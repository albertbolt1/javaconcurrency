package level2.p05.a_sharing;

/**
 * Problem 5.0.4: Setter or method parameter
 *
 * Create the two threads first, then give them the shared Counter through a
 * setCounter(...) method (or a method argument) before start(). Print the final value and
 * identityHashCode.
 */
public class S04_SetterOrParameter {



    static class Counter {
        int value = 0;
    }

    static class ThreadTester implements Runnable {
        Counter counter;

        public void setCounter(Counter counter) {
            this.counter = counter;
        }

        public void run() {
            for (int i = 0; i < 10000; i++) {
                counter.value++;
            }
            System.out.println("Test: " + System.identityHashCode(counter));
        }
    }

    public static void main(String[] args) throws Exception {
        // TODO: implement

        Counter counter = new Counter();
        ThreadTester task1 = new ThreadTester();
        ThreadTester task2 = new ThreadTester();

        task1.setCounter(counter);
        task2.setCounter(counter);

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + counter.value);
    }
}
