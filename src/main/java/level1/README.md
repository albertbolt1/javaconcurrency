# Level 1: Threads basics

## Problems

- [P01_HelloThreads](P01_HelloThreads.java) - Hello Threads
- [P02_JoinPartialSums](P02_JoinPartialSums.java) - Join
- [P03_Interrupt](P03_Interrupt.java) - Interrupt
- [P04_DaemonThreads](P04_DaemonThreads.java) - Daemon threads

## Key concepts

- A `Runnable` is just a task (one `run()` method). A `Thread` is the worker that executes it; nothing runs on a new thread until `start()` is called.
- `Thread` itself implements `Runnable`, so a `Thread` subclass is both task and worker.
- Implementing `Runnable` separates what to run from how to run it, so the same task can go to a thread or later to a thread pool. A `Thread` subclass is locked to one thread.
- Calling `run()` directly runs on the current thread; only `start()` creates a new thread.

## Findings per problem

### Problem 1: Hello Threads

- There are 3 ways to create the work: extend the `Thread` class, implement `Runnable`, or use a lambda (a shorthand way of writing a `Runnable`).
- A `Runnable` is just a task waiting for a thread to run it, so it has to be given to a thread or submitted to a thread pool.
- The loop can stop in the middle and other threads' output shows up because threads run concurrently: on multiple cores they run truly in parallel, and the OS scheduler can also preempt a thread and switch to another. A short loop may finish before any switch, so it may not show the interleaving.

### Problem 2: Join

- False sharing: each core has its own L1 cache and holds a copy of the cache line it is working on. The 5 elements of the array lie on the same cache line, so every core running one of the threads holds a copy of that same line (there is no guarantee that each thread gets its own core; the OS decides, and it only hurts when threads really run at the same time on different cores). When one core writes to it, the line becomes dirty and the coherence policy (like MESI) marks the other cores' copies invalid. Each of those cores then has to fetch the latest line again before its next write, and that causes the lag. The result stays correct; only performance suffers. Fix: keep a local sum per thread and write it to the array once at the end.
- `thread.join()`: the calling thread (main here, but it can be any thread) waits for that thread to finish its job and only moves on after that. The thread being joined is not blocked; it keeps running. If it has already finished, `join()` returns immediately.
- Start all the threads first and then join them all, so they run in parallel. Calling `start()` and `join()` together in one loop makes them run one after another.

### Problem 3: Interrupt

- `Thread.sleep(1000)` in main only puts main to sleep; the worker keeps running meanwhile.
- `interrupt()` doesn't stop the worker; it only sets an interrupted flag on it. When the worker is sleeping, the interrupt wakes it up and `sleep` throws `InterruptedException` inside the worker thread (not in main), so the worker's `catch` runs and it can exit. If the worker isn't sleeping at that moment, the flag stays set and the exception comes at the next `sleep`.
- A worker that never sleeps or waits never gets the exception, so its loop has to check `Thread.currentThread().isInterrupted()` itself.
- If the loop checks the flag and the thread isn't sleeping, the next check sees `true` and the loop exits. If the thread is sleeping, it wakes up inside the loop body and `sleep` throws, but `sleep` also clears the flag (back to `false`), so a loop that only reads the flag would keep running. So in the `catch` either `break`, or set the flag back to `true` with `Thread.currentThread().interrupt()` so the loop condition sees it and exits.

### Problem 4: Daemon threads

- Threads I create from `main` are non-daemon threads by default (a new thread inherits daemon status from the thread that creates it). `setDaemon(true)` must be called before `start()`.
- When the last non-daemon thread finishes, the JVM exits, and any daemon threads still running are terminated (abruptly, without finishing their work or running `finally` blocks).

## Gotchas / mistakes

- 
