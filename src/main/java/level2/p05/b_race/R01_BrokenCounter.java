package level2.p05.b_race;

/**
 * Problem 5: Race condition
 *
 * Two threads each increment a shared int 100_000 times. Show the wrong result, then fix it
 * with (a) synchronized, (b) ReentrantLock, (c) AtomicInteger. Compare timings.
 *
 * Sub-tasks (work through them in order; keep each as a method or small class here):
 *
 * 5.0.1-5.0.9 Ways to share an object between threads (static field, constructor
 *     injection, one Runnable for two threads, setter, lambda, anonymous class, inner
 *     class, singleton, and the not-shared extends Thread case): see the a_sharing folder. Do these first.
 * 5.1 Broken counter: two threads share ONE counter object (not per-thread fields) and
 *     increment it 100_000 times each. Expected 200_000. Run 10 times and print min/max
 *     of the results.
 * 5.2 Why it breaks: run the same code with 1, 2, 4 and 8 threads. Write down in your own
 *     words the read / add / write steps of counter++ and how updates get lost.
 * 5.3 synchronized method: make the increment a synchronized method on the counter.
 * 5.4 synchronized block: use a block with a private final lock object. What is the
 *     difference between locking on `this`, a private object and the class (static)?
 * 5.5 ReentrantLock: lock/unlock in try/finally. Then try tryLock() and a fair lock
 *     (new ReentrantLock(true)). What happens if you forget unlock()?
 * 5.6 AtomicInteger: use incrementAndGet(). Then write the same increment by hand as a
 *     compareAndSet retry loop.
 * 5.7 volatile is not enough: make the counter a volatile int and show it is still wrong.
 *     Why does volatile fix visibility but not atomicity?
 * 5.8 Check-then-act: a Bank account with `if (balance >= amt) balance -= amt`. Two
 *     threads withdraw at once and overdraw it. Fix it.
 * 5.9 Reentrancy: a synchronized method calling another synchronized method on the same
 *     object, and a ReentrantLock locked twice (getHoldCount). Why does it not deadlock?
 * 5.10 Timing: compare unsafe, synchronized, ReentrantLock and AtomicInteger with 1, 2, 4
 *     and 8 threads. Use System.nanoTime, a warm-up run and the average of several runs.
 */
public class R01_BrokenCounter extends Thread {


    static int temp;


    public void run() {
        for (int i = 0; i < 100_0000; i++) {
            temp++;
        }
    }


    public static void main(String[] args) throws Exception {
        
        R01_BrokenCounter thread1 = new R01_BrokenCounter();
        R01_BrokenCounter thread2 = new R01_BrokenCounter();

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final value of temp: " + (thread1.temp + thread2.temp));
    }
}
