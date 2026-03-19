import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public class FutureDemo {

        public static void main(String[] args) throws ExecutionException, InterruptedException {
            ExecutorService executorService = Executors.newSingleThreadExecutor();
            Future<?> future = executorService.submit(() -> System.out.println("Hello")); // runnable parameter
            Future<String> futureC = executorService.submit(() -> "Hello"); // callable parameter
            System.out.println(future.get()); // blocking call ( null )
            System.out.println(futureC.get()); // blocking call ( null )
            if (future.isDone()) {
                System.out.println("Task is done !");
            }
            executorService.shutdown();
        }

}
/*
1. Future.isDone()

Non-blocking check.

Returns true if:

The task finished normally,

The task was cancelled, or

The task threw an exception.

     Returns false if the task is still running or waiting to start.

👉 Think of it as a status flag.
It doesn’t wait — it just tells you right now if the task is over.


2. Future.get()

Blocking call.

Waits until the task is complete and then:

Returns the computed result (if task succeeded), or

Throws ExecutionException (if task threw an exception), or

Throws CancellationException (if task was cancelled).

👉 Think of it as actually collecting the result of the task.


How will you store the multiple future from executor.newFixedThreadPool(size);
Ans: Try to store them in List<Future>


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class FutureFactorialExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Future<Long>> futures = new ArrayList<>();

        // Submit 9 factorial tasks
        for (int i = 1; i <= 9; i++) {
            int num = i;
            Future<Long> future = executor.submit(() -> factorial(num));
            futures.add(future);
        }

        // Now we have multiple futures -> check their status
        for (int i = 0; i < futures.size(); i++) {
            Future<Long> f = futures.get(i);
            System.out.println("Task " + (i + 1) + " isDone? " + f.isDone());
        }

        System.out.println("---- Waiting for results ----");

        // Collect results (blocking until each is ready)
        for (int i = 0; i < futures.size(); i++) {
            Future<Long> f = futures.get(i);
            try {
                Long result = f.get(); // waits until task is done
                System.out.println("Factorial(" + (i + 1) + ") = " + result);
            } catch (Exception e) {
                System.out.println("Task " + (i + 1) + " failed: " + e);
            }
        }

        executor.shutdown();
    }

    private static long factorial(int n) {
        try {
            Thread.sleep(1000); // simulate long work
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}

output:

Task 1 isDone? false
Task 2 isDone? false
Task 3 isDone? false
Task 4 isDone? false
Task 5 isDone? false
Task 6 isDone? false
Task 7 isDone? false
Task 8 isDone? false
Task 9 isDone? false
---- Waiting for results ----
Factorial(1) = 1
Factorial(2) = 2
Factorial(3) = 6
Factorial(4) = 24
Factorial(5) = 120
Factorial(6) = 720
Factorial(7) = 5040
Factorial(8) = 40320
Factorial(9) = 362880


 */
