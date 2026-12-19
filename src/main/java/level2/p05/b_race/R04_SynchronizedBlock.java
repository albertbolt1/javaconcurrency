package level2.p05.b_race;

/**
 * Problem 5.4: synchronized block
 *
 * Purpose: a synchronized METHOD always locks on `this`. A synchronized BLOCK lets you
 * choose the lock object and lock only the lines that need it. Learn what each choice
 * of lock means and when it protects (or silently fails to protect) your data.
 *
 * Part 1: synchronized block with a private final lock object
 *   - Use the same shared counter and thread counts (1, 2, 4, 8 threads, 100_000
 *     increments each) as R03. Keep a `private final Object lock = new Object();` in the
 *     counter and wrap only `value++` in `synchronized (lock) { ... }`.
 *   - Check the result is always numThreads * 100_000, and print the expected value.
 *
 * Part 2: the three locks, and what each one means
 *   (a) synchronized (this): the same lock as a synchronized instance method. Anyone
 *       who has a reference to the object can also lock on it, so outside code can
 *       interfere with your locking.
 *   (b) synchronized (lock) with a private final object: only your own class can take
 *       this lock, so nobody outside can block you by accident.
 *   (c) static synchronized method, or synchronized (SomeClass.class): the lock is the
 *       Class object, shared by the whole program, not by one instance.
 *   Experiment for (a) vs (c): make two Counter objects. Increment one from a thread
 *   using a synchronized instance method and the other from a thread using a static
 *   synchronized method on a shared static field. Which threads wait for each other,
 *   and which do not? Print timestamps or use a sleep inside the lock to see it.
 *
 * Part 3: the broken lock (do this on purpose)
 *   - Give every thread its OWN lock object (for example create `new Object()` inside the
 *     Runnable) while they still share one counter. Show the result is wrong again.
 *     Why? A lock only protects when all threads use the SAME lock object.
 *
 * Part 4: keep the critical section small
 *   - Put a slow, unrelated step (like Thread.sleep(1) or a println) outside the
 *     synchronized block versus inside it, and compare the total time. What does a
 *     smaller critical section buy you?
 *
 * Write down in your own words: what is the lock, who can hold it, and what do other
 * threads do while one thread holds it?
 */
public class R04_SynchronizedBlock {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
