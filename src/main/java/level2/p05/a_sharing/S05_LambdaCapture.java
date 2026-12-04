package level2.p05.a_sharing;

/**
 * Problem 5.0.5: Lambda capturing a holder
 *
 * A lambda cannot modify a captured local int. Share state in a lambda using (a) your own
 * Counter object and (b) a one-element int[]. Try modifying a captured local int and read
 * the compiler error.
 */
public class S05_LambdaCapture {


    static class Counter {
        int value = 0;
    }
    public static void main(String[] args) throws Exception {
        // TODO: implement

        Counter counter = new Counter();

        int[] a = new int[1];

        Runnable task1 = () -> {
            for (int i = 0; i < 10000; i++) {
                a[0]++;
            }
        };

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task1);

        thread1.start();
        thread2.start();
        
        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + a[0]);


    }
}
