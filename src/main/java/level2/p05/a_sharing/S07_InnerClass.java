package level2.p05.a_sharing;

/**
 * Problem 5.0.7: Inner class vs static nested class
 *
 * Use a non-static inner class that increments a field of the enclosing object, so both
 * threads share the outer object's field. Then try a static nested class and see why it
 * cannot see the outer instance fields.
 */
public class S07_InnerClass {

    int counter = 0;

    class Worker implements Runnable {
        public void run() {
            for (int i = 0; i < 10000; i++) {
                counter++;
            }
        }
    }

    public static void main(String[] args) throws Exception {


        S07_InnerClass outer = new S07_InnerClass();

        Worker worker = outer.new Worker();

        Worker worker2 = outer.new Worker();

        Thread thread1 = new Thread(worker);
        Thread thread2 = new Thread(worker2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + outer.counter);
        
    }
}
