# Java Concurrency Practice Problems

Ordered by difficulty. For each: write a runnable `main`, and verify the result by running it many times (race bugs hide).

## Level 1: Threads basics
1. **Hello Threads** – Start 3 threads (via `Thread`, `Runnable`, and a lambda) that each print their name and a number 1–5. Observe the interleaving.
2. **Join** – Spawn 5 threads that each compute a partial sum of 1..1_000_000 (split into ranges). `join()` all, then print the total.
3. **Interrupt** – Worker thread loops printing "working" every 200ms. Main interrupts it after 1s; the worker must exit cleanly.
4. **Daemon threads** – Show that a JVM exits while a daemon thread is still running but waits for a non-daemon one.

## Level 2: Shared state & synchronization
5. **Race condition** – Two threads each increment a shared `int` 100_000 times. Show the wrong result, then fix it with (a) `synchronized`, (b) `ReentrantLock`, (c) `AtomicInteger`. Compare timings.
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
14. **Fixed pool** – Submit 20 tasks to a pool of 4; print which thread ran each.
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
- Read about the Java Memory Model (happens-before) and explain why #10 breaks.
