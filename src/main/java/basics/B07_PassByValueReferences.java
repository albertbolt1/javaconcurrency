package basics;

/**
 * Basic Java 7: References and pass by value
 *
 * Goal: know what a method can and cannot change in the caller.
 *
 * Setup: `static class Counter { int value; }` inside this class.
 *
 * Steps:
 *  1. Write `static void changeInt(int n)` that sets n = 99. Call it with a local int and
 *     print the local afterwards.
 *  2. Write `static void changeString(String s)` that sets s = "changed". Same test.
 *  3. Write `static void changeField(Counter c)` that sets c.value = 99. Same test.
 *  4. Write `static void reassign(Counter c)` that sets c = new Counter() and c.value = 99.
 *     Same test.
 *
 * Expected: 1, 2 and 4 leave the caller's values unchanged; 3 changes the caller's object.
 * Explain in your own words: Java passes a copy of the reference; what does the copy let
 * you do, and what can you not do?
 */
public class B07_PassByValueReferences {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
