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

- 

### Problem 3: Interrupt

- 

### Problem 4: Daemon threads

- 

## Gotchas / mistakes

- 
