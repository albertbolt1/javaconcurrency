package basics;

/**
 * Basic Java 3: Inner class vs static nested class
 *
 * Goal: tell an inner class (needs an outer object) from a static nested class (does not).
 *
 * Setup: in this class add an instance field `int x = 5;`, a non-static `class Inner` and a
 * `static class Nested`.
 *
 * Steps:
 *  1. Give Inner a method that prints x. Give Nested a method that tries to print x. Read
 *     the error for Nested, then comment it out.
 *  2. In main create a Nested with plain `new Nested()` and call its method.
 *  3. Try `new Inner()` in main and read the error. Then create an outer object first and
 *     use `outer.new Inner()`.
 *  4. Create two outer objects with different x values and show each Inner reads its own
 *     outer's x.
 *
 * Expected: Inner prints the x of the outer object it was created from; Nested cannot see x.
 * Explain in your own words: what does an Inner object hold that a Nested object does not?
 */
public class B03_InnerVsStaticNested {


    int x = 5;

    B03_InnerVsStaticNested(int x) {
        this.x = x;
    }

    class Inner {

        void printX() {
            System.out.println("Inner sees x = " + x);
        }
    }

    static class Nested {

        void printX() {
            // System.out.println("Nested sees x = " + x);
        }

    }
    public static void main(String[] args) throws Exception {

        new Nested().printX();
        new B03_InnerVsStaticNested(10).new Inner().printX();   
        new B03_InnerVsStaticNested(20).new Inner().printX();
    }
}
