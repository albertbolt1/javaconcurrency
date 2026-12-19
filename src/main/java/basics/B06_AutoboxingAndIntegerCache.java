package basics;

/**
 * Basic Java 6: Autoboxing and the Integer cache
 *
 * Goal: understand why == on boxed numbers can surprise you, and why an int has no
 * identity hash of its own (the mistake in S01 and S09).
 *
 * Steps:
 *  1. Compare `Integer a = 127, b = 127;` with == and equals(). Print both.
 *  2. Compare `Integer c = 1000, d = 1000;` with == and equals(). Print both.
 *  3. Print System.identityHashCode for a, b, c and d.
 *  4. Take `int n = 1000;` and call System.identityHashCode(n) twice. Print both and note
 *     they differ.
 *  5. Repeat step 4 with `int m = 5;` and note they match.
 *
 * Expected: 127 values are the same object (cached); 1000 values are not. identityHashCode
 * of a primitive int boxes it first.
 * Explain in your own words: why is == wrong for comparing Integer values, and why does
 * identityHashCode(int) prove nothing about sharing?
 */
public class B06_AutoboxingAndIntegerCache {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
