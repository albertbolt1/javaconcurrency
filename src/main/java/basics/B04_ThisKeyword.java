package basics;

/**
 * Basic Java 4: this
 *
 * Goal: understand `this` as "the current object" in constructors and instance methods.
 *
 * Setup: a `static class Point` inside this class with fields `int x, y`.
 *
 * Steps:
 *  1. Write a constructor `Point(int x, int y)` that uses `this.x = x;` and `this.y = y;`.
 *     Remove the `this.` from one line and show the field stays 0 (the parameter shadows
 *     the field).
 *  2. Add a second constructor `Point(int x)` that calls `this(x, 0)`.
 *  3. Add an instance method that prints `this` and System.identityHashCode(this). Call it
 *     on two different Points and show the hashes differ.
 *  4. Add a method `Point self() { return this; }` and show p.self() == p.
 *  5. Try `this` in main (static) and read the error.
 *
 * Expected: this is a different object for each Point; main has no `this`.
 * Explain in your own words: what does `this` point to, and why is there no `this` in a
 * static method?
 */
public class B04_ThisKeyword {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
