package basics;

/**
 * Basic Java 1: Static vs instance fields
 *
 * Goal: see that a static field has ONE copy shared by all objects, and an instance field has
 * one copy PER object.
 *
 * Setup: put `static class Box` inside this class with `static int total = 0;` and
 * `int size;`.
 *
 * Steps:
 *  1. Create 3 Box objects with sizes 10, 20, 30.
 *  2. In a method or constructor, add each size to `total`.
 *  3. Print total and the three sizes.
 *  4. Read total through the class name (Box.total) and through an instance (box1.total).
 *     Note what the IDE warns about the second one.
 *  5. Change box1.size and show box2.size does not change. Change Box.total and show all
 *     three boxes see it.
 *
 * Expected: total = 60 for every box; each box keeps its own size.
 * Explain in your own words: where does each field live, and why is box1.total a
 * confusing way to write it?
 */
public class B01_StaticVsInstanceFields {

    static class Box {
        static int total = 0;
        int size;


        Box(int size) {
            this.size = size;
            total += size;
        }
    }

    public static void main(String[] args) throws Exception {
        Box box1 = new Box(10);
        Box box2 = new Box(20);
        Box box3 = new Box(30);


        System.out.println("Box1 size: " + box1.size);
        System.out.println("Box2 size: " + box2.size);
        System.out.println("Box3 size: " + box3.size);
        System.out.println("Total: " + Box.total);

    }
}
