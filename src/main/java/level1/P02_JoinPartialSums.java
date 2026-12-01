package level1;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem 2: Join
 *
 * Spawn 5 threads that each compute a partial sum of 1..1_000_000 (split into ranges).
 * join() all, then print the total.
 */
public class P02_JoinPartialSums {

    public static void main(String[] args) throws Exception {

        List<Thread> threads = new ArrayList<>();
        long[] partialSums = new long[5];

        int rangeSize = 1_000_000 / 5;

    
        for(int i=0;i<5;i++){

            final int threadIndex = i;
            final int startIndex = i * rangeSize + 1;
            final int endIndex = (i + 1) * rangeSize;

            Runnable task = () -> {
                long tempAnswer = 0;
                for(long j = startIndex; j <= endIndex; j++){
                    tempAnswer += j;
                }
                partialSums[threadIndex] = tempAnswer;
            };

            threads.add(new Thread(task));
        }

        for(Thread thread : threads){
            thread.start();
        }

        for(Thread thread : threads){
            thread.join();
        }

        long total = 0;
        for(long sum : partialSums){
            total += sum;
        }
        System.out.println("Total: " + total);
    }
}
