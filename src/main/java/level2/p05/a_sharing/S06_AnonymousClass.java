package level2.p05.a_sharing;

/**
 * Problem 5.0.6: Anonymous class
 *
 * Use new Runnable() { ... } that increments a shared Counter held in a final local
 * variable. Compare with the lambda version.
 */
public class S06_AnonymousClass {


    static class Counter {
        int value = 0;
    }
    public static void main(String[] args) throws Exception {
        // TODO: implement

         final Counter counter = new Counter();

        Runnable task1 = new Runnable() {

           

            @Override
            public void run() {
                for (int i = 0; i < 10000; i++) {
                    counter.value++;
                }
            
            }
            
        };

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task1);

        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + counter.value);


    }
}
