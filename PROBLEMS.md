# Java Concurrency Practice Problems

Ordered by difficulty. For each: write a runnable `main`, and verify the result by running it many times (race bugs hide).

## Level 1: Threads basics
1. **Hello Threads** – Start 3 threads (via `Thread`, `Runnable`, and a lambda) that each print their name and a number 1–5. Observe the interleaving.
2. **Join** – Spawn 5 threads that each compute a partial sum of 1..1_000_000 (split into ranges). `join()` all, then print the total.
3. **Interrupt** – Worker thread loops printing "working" every 200ms. Main interrupts it after 1s; the worker must exit cleanly.
4. **Daemon threads** – Show that a JVM exits while a daemon thread is still running but waits for a non-daemon one.

## Level 2: Shared state & synchronization
5. **Race condition** – Two threads each increment a shared `int` 100_000 times. Show the wrong result, then fix it with (a) `synchronized`, (b) `ReentrantLock`, (c) `AtomicInteger`. Compare timings.
   - 5.0 Ways to share an object between threads (do these first; files in `level2/p05/a_sharing/`):
     - 5.0.1 Static field
     - 5.0.2 Constructor injection
     - 5.0.3 One `Runnable`, two threads
     - 5.0.4 Setter or method parameter
     - 5.0.5 Lambda capturing a holder (own object, `int[]`)
     - 5.0.6 Anonymous class
     - 5.0.7 Inner class vs static nested class
     - 5.0.8 Singleton
     - 5.0.9 Not shared: `extends Thread` with an instance field
     - 5.0.10 `this` in a lambda vs an anonymous class
   - 5.1 (files in `level2/p05/b_race/`) Broken counter: two threads share ONE counter object; run 10 times, print min/max.
   - 5.2 Why it breaks: try 1, 2, 4, 8 threads; explain the read/add/write steps of `counter++`.
   - 5.3 `synchronized` method.
   - 5.4 `synchronized` block with a private lock; lock on `this` vs private object vs class.
   - 5.5 `ReentrantLock` in try/finally; `tryLock()`; fair lock; what if you forget `unlock()`.
   - 5.6 `AtomicInteger.incrementAndGet()`, then a hand-written `compareAndSet` retry loop.
   - 5.7 `volatile` is not enough: show a volatile counter is still wrong.
   - 5.8 Check-then-act: bank withdraw `if (balance >= amt)` race; fix it.
   - 5.9 Reentrancy: nested `synchronized` and a twice-locked `ReentrantLock` (`getHoldCount`).
   - 5.10 Timing: all four versions with 1, 2, 4, 8 threads (warm-up, average of runs).
6. **Ping-Pong** – Two threads print "ping" and "pong" alternately, 10 times each, using `wait/notify`.
7. **Odd/Even printer** – Two threads print 1..20, one odd and one even, in order.
8. **Print in sequence** – Three threads print A, B, C in order, repeated 5 times (ABCABC...).
9. **Deadlock** – Write a program that deadlocks with two locks, then fix it (lock ordering or `tryLock` with timeout).
10. **volatile visibility** – Show a stop-flag bug without `volatile`, and the fix.

## Level 3: Producer-Consumer
11. **Manual bounded buffer** – Implement `BoundedBuffer<T>` with `wait/notifyAll`. 2 producers, 2 consumers.
12. **Same with Lock + Conditions** – `notFull` / `notEmpty` conditions.
13. **BlockingQueue version** – Redo with `ArrayBlockingQueue`; implement clean shutdown using a poison pill.

## Level 4: Executors & thread pools
14. **Fixed pool** – Submit 20 tasks to a pool of 4; print which thread ran each. Also: have the tasks share one object (another way of sharing state).
15. **Future** – Submit `Callable<Integer>` tasks (sleep random time, return square). Collect results with `Future.get()`; use `invokeAll` and `invokeAny`.
16. **Timeouts** – `future.get(timeout)` and cancelling a slow task.
17. **ScheduledExecutorService** – Heartbeat every 1s for 5s; also a one-shot delayed task.
18. **Graceful shutdown** – `shutdown`, `awaitTermination`, `shutdownNow` correctly.
19. **Custom thread pool** – Build your own `MyThreadPool` (worker threads + blocking queue, `submit(Runnable)`, `shutdown()`).
20. **ThreadPoolExecutor tuning** – Configure core/max/queue/rejection policy; trigger and handle `RejectedExecutionException`.

## Level 5: Synchronizers
21. **CountDownLatch (wait for workers)** – Main waits for 5 workers to finish initialization.
22. **CountDownLatch (start gun)** – 5 runners wait for a start signal, then race; main measures total time.
23. **CyclicBarrier** – 4 threads do 3 phases of work; no thread starts phase N+1 until all finish phase N. Use the barrier action to print phase summaries.
24. **Semaphore – connection pool** – 3 connections, 10 threads; implement acquire/release with a `Semaphore`.
25. **Semaphore – rate limit** – Limit to 2 concurrent downloads.
26. **Phaser** – Re-do #23 with dynamic registration (threads that join/leave mid-way).
27. **Exchanger** – Two threads swap buffers (filler / emptier).
28. **Custom CountDownLatch** – Implement your own latch using `wait/notify` or `AbstractQueuedSynchronizer`.

## Level 6: Concurrent collections & atomics
29. **ConcurrentHashMap word count** – Count words from many text chunks in parallel using `merge`/`compute`. Compare with a `synchronizedMap`.
30. **LongAdder vs AtomicLong** – Benchmark under high contention.
31. **CopyOnWriteArrayList** – Listener registry with concurrent add/remove/notify.
32. **Compare-And-Swap** – Implement a lock-free counter and a lock-free stack (Treiber stack) with `AtomicReference`.
33. **ReadWriteLock cache** – Read-heavy cache; many readers, occasional writer. Then try `StampedLock` optimistic reads.

## Level 7: CompletableFuture & async
34. **Chain** – `supplyAsync` → `thenApply` → `thenAccept`, with a custom executor.
35. **Combine** – Fetch (simulated) price and exchange rate in parallel, `thenCombine` to compute the result.
36. **allOf / anyOf** – Call 5 fake services; collect all results, then take the fastest one.
37. **Error handling** – `exceptionally`, `handle`, and timeouts (`orTimeout`, `completeOnTimeout`).
38. **Parallel streams & ForkJoin** – Sum a huge array using `RecursiveTask`; compare with parallel stream and a sequential loop.
39. **Virtual threads** – Run 100_000 tasks that sleep 1s using virtual threads vs a platform-thread pool. Compare.

## Level 8: Classic problems
40. **Dining Philosophers** – 5 philosophers, no deadlock, no starvation.
41. **Readers-Writers** – Writer-preference and reader-preference variants.
42. **Sleeping Barber** – Semaphores/conditions; limited waiting chairs.
43. **H2O (building molecules)** – Threads for H and O; release in groups of 2H+1O (barrier + semaphores).
44. **Bank transfer** – Many accounts, concurrent `transfer(a, b, amt)`; no deadlock, total money invariant holds. Try ordered locking, then `tryLock`.
45. **Thread-safe LRU cache** – `get/put` with capacity and eviction, safe under concurrency (then try a striped/segmented version).
46. **Rate limiter** – Token bucket and sliding window, thread-safe.

## Level 9: Larger systems
47. **Web crawler** – Concurrent crawler over a fake link graph; visit each URL once, bounded concurrency, terminate when done.
48. **Pipeline** – Multi-stage pipeline (read → transform → write), each stage with its own pool and bounded queue, backpressure and clean shutdown.
49. **Pub/Sub event bus** – Topics, subscribers on their own threads, slow-subscriber isolation.
50. **Job scheduler** – Tasks with dependencies (DAG), executed in parallel as dependencies resolve; detect cycles.
51. **Async logger** – Many producer threads, a single writer thread, batching, flush on shutdown.
52. **Mini actor system / Map-Reduce** – Mailbox-per-actor, or parallel map-reduce over files with a custom reducer.

## Stretch
- Write a stress test harness that runs any solution 1000× and detects flakiness.
- Use `jstack`/VisualVM to inspect your deadlock (#9) live.
- Share state with `ThreadLocal` (the opposite case: each thread gets its own copy).
- Read about the Java Memory Model (happens-before) and explain why #10 breaks.

## Basic Java (files in `src/main/java/basics/`)

Small exercises on Java basics that came up while doing the concurrency problems.

1. **Static vs instance fields** – Make a class Box with a static int total and an instance int size. Create 3 Box objects, set each size differently and add each size to total. Print total and every size. Then access the static field through the class name and through an instance and note what the compiler/IDE says.
2. **What a static method cannot do** – In a class with an instance field and an instance method, try to use the field and call the method from main (a static method). Read both compile errors. Then fix each error in two ways: make the member static, or create an object first.
3. **Inner class vs static nested class** – Write an Outer class with an instance field, one inner class and one static nested class. Create both from main (the inner one needs an Outer object, outer.new Inner()). Show the inner class reading the outer field and explain why the static nested one cannot.
4. **this** – Write a class with a constructor whose parameter has the same name as the field (use this.x = x). Print this inside an instance method and try it in a static method to read the error. Use this to call another constructor (this(...)).
5. **Private constructor** – Write a class with a private constructor and a static factory method create(). Try new on it from another class and read the error. Then try from a static nested class of the same outer class and see it compile.
6. **Autoboxing and the Integer cache** – Compare Integer a = 127, b = 127 and Integer c = 1000, d = 1000 with == and equals(). Print System.identityHashCode for each. Explain why a primitive int has no identity hash of its own (this is what confused S01 and S09).
7. **References and pass by value** – Write a method that takes an int, a String and a Counter object and tries to change each (reassign the parameter, and change a field). Print the caller's values afterward. Explain which changes are visible to the caller and why.
8. **Effectively final and captured variables** – Capture a local int in a lambda and in an anonymous class and read the error when you change it. Then share state through a Counter object and an int[] holder. Explain why the object works.
9. **this in lambda vs anonymous class** – In an instance method, build a lambda and an anonymous class that print this. Show they print different objects and how Outer.this reaches the enclosing object.
10. **final: variable vs object** – Declare a final int, a final field and a final reference to a Counter. Try to reassign each and read the errors. Then change a field of the object the final reference points to and show it is allowed. Explain why `private final Object lock` still lets the object's own state change, and why final protects the lock from being swapped.
11. **Object identity: ==, equals, hashCode** – Create two `new Object()` and compare them with == and equals(). Print each with toString and System.identityHashCode and read the default Class@hash text. Do the same with two `new Counter()` objects that have the same field values. Explain what identity means, and why any `new Object()` makes a perfectly good lock.
12. **Class objects: Foo.class and getClass()** – Create two instances of a class and show getClass() == Foo.class for both and that they give the same Class object. Print the identityHashCode of the Class object from each instance. Explain why static synchronized (the Class object) is one lock for the whole program, while synchronized (this) is one lock per instance.
13. **Bad lock candidates (no threads, just identity)** – Show with == that two identical string literals are the same object but `new String("a")` is not. Show that an Integer variable changes identity after `i++` (print identityHashCode before and after, use a value above 127). Explain why locking on a String literal, a boxed Integer or a changing reference is a bad idea.
14. **try / finally** – Write a method that does work inside try and prints a message in finally. Call it when the work finishes normally, when it throws, and when it returns early. Show finally runs in all three cases. Explain why a lock must be released in a finally block.
15. **Created once vs created per call** – Make a class with `private final Object a = new Object();` as a field and a method that does `Object b = new Object();` locally. Call the method twice on the same instance and print identityHashCode of a and b each time. Show a is the same, b is new each call. Explain why a lock created inside a Runnable's run() would not protect anything.
