package level2.p05.a_sharing;

/**
 * Problem 5.0.8: Singleton
 *
 * Write a class with a private constructor and a static getInstance() that both threads
 * call. Show both threads get the same object (identityHashCode). Note what could go wrong
 * if two threads call getInstance() the very first time.
 */

class Singleton {

    private Singleton() {

    }

    static Singleton singleton = null;

    static Singleton getInstance() {
        if(singleton == null) {
            singleton = new Singleton();
        }
        return singleton;
    }
} 

public class S08_Singleton {

    public static void main(String[] args) throws Exception {
        
        Runnable task = () -> {
            Singleton singleton = Singleton.getInstance();
            System.out.println("Test: " + System.identityHashCode(singleton));
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();
    }
}
