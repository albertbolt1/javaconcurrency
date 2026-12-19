package basics;

/**
 * Basic Java 8: Effectively final and captured variables
 *
 * Goal: see which local variables a lambda or anonymous class can use and change.
 *
 * Setup: `static class Counter { int value; }` inside this class.
 *
 * Steps:
 *  1. In main, `int n = 0;` then write a lambda Runnable that prints n. Run it.
 *  2. Add `n++` inside the lambda. Read the error, then remove it.
 *  3. Instead, change n AFTER the lambda (outside it). Read the error on the lambda.
 *     Remove the change.
 *  4. Repeat steps 1 to 3 with an anonymous class instead of a lambda.
 *  5. Share state properly: capture a Counter object, then an int[1], and increment them
 *     inside the lambda. Print the results.
 *
 * Expected: captured locals cannot be modified (inside or outside); the contents of a
 * captured object or array can.
 * Explain in your own words: why does Java require captured locals to be effectively
 * final, and why do the object and array versions work?
 */
public class B08_EffectivelyFinal {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
