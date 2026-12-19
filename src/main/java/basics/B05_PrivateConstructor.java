package basics;

/**
 * Basic Java 5: Private constructor
 *
 * Goal: see that `private` limits who can call a constructor, and use a static factory.
 *
 * Setup: a top-level class `Secret` in this same file (outside the public class) with a
 * private constructor and `static Secret create()` that calls it.
 *
 * Steps:
 *  1. In main call `Secret.create()` and print the object.
 *  2. In main write `new Secret()` and read the error. Comment it out.
 *  3. Move Secret inside this class as a `static class Secret` (nested). Now `new Secret()`
 *     from main compiles. Note why (nested and outer classes can use each other's private
 *     members).
 *  4. Make create() count how many objects were made with a static counter, and call it
 *     3 times.
 *
 * Expected: step 2 fails when Secret is a separate top-level class, step 3 compiles when
 * nested.
 * Explain in your own words: who may call a private constructor, and what is the factory
 * method for?
 */
public class B05_PrivateConstructor {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
