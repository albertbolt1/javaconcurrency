package basics;

/**
 * Basic Java 2: What a static method cannot do
 *
 * Goal: see exactly what a static method (like main) cannot reach without an
 * object.
 *
 * Setup: put `int count = 0;` and `void hello()` (instance members) in this
 * class, next to
 * main. Keep `static` helpers separate.
 *
 * Steps:
 * 1. In main, write `count++` and `hello()`. Read the two compile errors, then
 * comment
 * them out.
 * 2. Fix the first way: make count and hello() static. Run it.
 * 3. Undo that. Fix the second way: in main, create `B02_StaticMethodLimits obj
 * = new
 * B02_StaticMethodLimits();` and use obj.count++ and obj.hello(). Run it.
 * 4. Try `this` inside main and read the error.
 *
 * Expected: both fixes compile and run; step 1 and 4 do not.
 * Explain in your own words: why can a static method not see instance members,
 * and what
 * is `this` missing in main?
 */
public class B02_StaticMethodLimits {

    int count = 0;

    void hello() {
        System.out.println("Hello");
    }

    public static void main(String[] args) throws Exception {

        B02_StaticMethodLimits obj = new B02_StaticMethodLimits();

        obj.count++;
        obj.hello();

    }
}
