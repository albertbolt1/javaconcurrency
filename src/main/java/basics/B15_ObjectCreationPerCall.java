package basics;

/**
 * Basic Java 15: Created once vs created per call
 *
 * Make a class with `private final Object a = new Object();` as a field and a method that
 * does `Object b = new Object();` locally. Call the method twice on the same instance and
 * print identityHashCode of a and b each time. Show a is the same, b is new each call.
 * Explain why a lock created inside a Runnable's run() would not protect anything.
 */
public class B15_ObjectCreationPerCall {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
