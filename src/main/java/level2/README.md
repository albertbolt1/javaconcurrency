# Level 2: Shared state & synchronization

## Problems

- [R01_BrokenCounter](p05/b_race/R01_BrokenCounter.java) - Race condition
- [P06_PingPong](P06_PingPong.java) - Ping-Pong
- [P07_OddEvenPrinter](P07_OddEvenPrinter.java) - Odd/Even printer
- [P08_PrintInSequence](P08_PrintInSequence.java) - Print in sequence
- [P09_Deadlock](P09_Deadlock.java) - Deadlock
- [P10_VolatileVisibility](P10_VolatileVisibility.java) - volatile visibility

## Key concepts

- 

## Findings per problem

### Problem 5: Race condition

- Gotcha: each instance gets its own copy of its fields, so two `Thread` objects of the same class each increment their own counter and there is no race. To share a counter, it has to be `static` or one shared object that both threads hold a reference to.

#### 5.0 Ways to share an object

##### 5.0.1 Static field
- 

##### 5.0.2 Constructor injection
- 

##### 5.0.3 One Runnable, two threads
- `start()` makes a new thread that runs `run()`. A `Thread` keeps a reference to the `Runnable` I give it (it doesn't copy it), so with one `Runnable` object both threads run `run()` on the same object. The `Counter` is created once, with that object, so they share it. Fields of an object that several threads hold are shared; local variables inside `run()` (like the loop `i`) are separate per thread. Two `new TestThread()` would mean two objects and two counters, so nothing shared.

##### 5.0.4 Setter or method parameter
- 

##### 5.0.5 Lambda capturing a holder
- 

##### 5.0.6 Anonymous class
- 

##### 5.0.7 Inner class vs static nested class
- 

##### 5.0.8 Singleton
- A private constructor means only code inside the class can create it, so `getInstance()` is the only way in. The lazy version (check `== null`, then create) breaks when two threads call it the first time: both can read `singleton` as null and go on to create it, because a thread can be paused right after the check. The second assignment overwrites the first, so the threads can end up with different objects. The check and the creation together are a critical region (a check-then-act race): they must run by one thread at a time.

##### 5.0.9 Not shared: extends Thread with an instance field
- This is different from S01 (static field): a static field belongs to the class, so there is one copy and all instances share it. An instance field belongs to one object, so every instance created with `new` gets its own copy. Two `extends Thread` objects each increment their own counter, so nothing is shared and there is no race (each ends at exactly the loop count).
- A primitive `int` has no identity: `System.identityHashCode(int)` boxes it into an `Integer`, so its hash proves nothing about sharing. To check sharing, hash an object (like a `Counter`).

##### 5.0.10 this in a lambda vs an anonymous class
- 

#### 5.1 Broken counter
- 

#### 5.2 Why it breaks
- Running the shared counter with 1, 2, 4 and 8 threads: the more threads, the more updates are lost. With 1 thread the result is always exact because nothing can interfere. (It's a tendency, not a rule, since the results are random.)

#### 5.3 synchronized method
- `synchronized` on a method works because when a thread calls `increment()` it does the whole read, add and write before any other thread can start its own: other threads calling a synchronized method on the same object wait until the lock is released. It only protects code that takes the same lock (so all threads must share the same object), and releasing the lock also makes the written value visible to the next thread that takes it.

#### 5.4 synchronized block
- 

#### 5.5 ReentrantLock
- 

#### 5.6 AtomicInteger and CAS
- 

#### 5.7 volatile is not enough
- 

#### 5.8 Check-then-act
- 

#### 5.9 Reentrancy
- 

#### 5.10 Timing
- 

### Problem 6: Ping-Pong

- 

### Problem 7: Odd/Even printer

- 

### Problem 8: Print in sequence

- 

### Problem 9: Deadlock

- 

### Problem 10: volatile visibility

- 

## Gotchas / mistakes

- 
