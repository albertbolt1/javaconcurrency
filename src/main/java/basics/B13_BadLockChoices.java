package basics;

/**
 * Basic Java 13: Bad lock candidates (no threads, just identity)
 *
 * Show with == that two identical string literals are the same object but `new
 * String("a")` is not. Show that an Integer variable changes identity after `i++` (print
 * identityHashCode before and after, use a value above 127). Explain why locking on a
 * String literal, a boxed Integer or a changing reference is a bad idea.
 */
public class B13_BadLockChoices {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
