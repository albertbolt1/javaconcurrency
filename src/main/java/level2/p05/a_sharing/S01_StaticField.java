package level2.p05.a_sharing;

/**
 * Problem 5.0.1: Static field
 *
 * Two threads each increment 1000 times a counter that is a static field of the class.
 * Print the final value, and System.identityHashCode of the counter inside each thread to
 * show it is one object. (No locking yet, so small losses are fine; the point is that both
 * threads touch the same data.)
 */
public class S01_StaticField extends Thread{


    static int counter = 0;

    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter++;
        }
    }

    public static void main(String[] args) throws Exception {
       
        S01_StaticField thread1 = new S01_StaticField();
        S01_StaticField thread2 = new S01_StaticField();

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final value of counter: " + counter);
    }
}
