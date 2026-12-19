package basics;

/**
 * Basic Java 9: this in lambda vs anonymous class
 *
 * Goal: see that `this` means different objects in a lambda and in an anonymous class.
 *
 * Setup: this class with a non-static method `void run()` and an `int id` field. Create
 * the object in main and call the method.
 *
 * Steps:
 *  1. Inside run(), build a lambda Runnable that prints `this` and identityHashCode(this).
 *     Call it.
 *  2. Inside run(), build an anonymous-class Runnable that prints `this` and
 *     identityHashCode(this). Call it.
 *  3. Print identityHashCode of the enclosing object (print it from run() directly).
 *  4. Inside the anonymous class, print B09_LambdaVsAnonymousThis.this and its hash.
 *
 * Expected: the lambda's `this` matches the enclosing object; the anonymous class's `this`
 * is a different object; Outer.this inside it matches the enclosing object.
 * Explain in your own words: what does `this` mean in each, and why does it matter if you
 * write synchronized (this) there?
 */
public class B09_LambdaVsAnonymousThis {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
