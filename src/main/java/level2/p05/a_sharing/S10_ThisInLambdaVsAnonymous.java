package level2.p05.a_sharing;

/**
 * Problem 5.0.10: this in a lambda vs an anonymous class
 *
 * Inside an instance method of this class, create (a) a lambda Runnable and (b) an
 * anonymous-class Runnable. In each, print System.identityHashCode(this) next to the
 * identityHashCode of the enclosing S10 object. Which one matches, and why?
 * Then, inside the anonymous class, print the enclosing object with S10_ThisInLambdaVsAnonymous.this
 * and show it matches the enclosing object's hash.
 * Finally, run both Runnables on a thread and explain in your own words what `this` means
 * in each, and why that would matter if you wrote synchronized (this) inside them.
 */
public class S10_ThisInLambdaVsAnonymous {

    public static void main(String[] args) throws Exception {
        // TODO: implement
    }
}
