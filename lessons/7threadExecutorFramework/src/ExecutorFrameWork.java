import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorFrameWork {

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (int i = 1; i < 10; i++) {
            int finalI = i;
            executor.submit(() -> {
                long result = factorial(finalI);
                System.out.println(result);
            });

        }

        try {
            executor.awaitTermination(1, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        executor.shutdown();

        System.out.println("Total time " + (System.currentTimeMillis() - startTime));
    }

    private static long factorial(int n) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /*
    * Important Learnings
    * shutdown() → finish pending + running tasks (graceful).
    * shutdownNow() → attempts to stop running tasks (interrupts them) and discards pending ones from the queue.
    * awaitTermination() -> only works when called after shutdown() before calling it, it doesnt do anything.
    * awaitTermination() -> You are telling your main thread to wait(pause) till executor's worker threads to finish
    * all tasks or timeout reached. It means if all threads complete their job before timeout the main thread will resume
    * just after it no matter if timeout is reached or not.
    * Its not a blind wait like Thread.sleep(guessTime)
    * But what if the timeout is reached and you still wants to block the main thread so that all the executors thread can
    * complete
    *
    * awaitTermination() returns true or false. If all your executor's threads pending tasks are done it will return true or if
    * not done and timeout reached it will return false. So to exactly wait till all the tasks are done we can do the following
    *
            try {
                while(!executor.awaitTermination(1, Timeout.MILLISECONDS)) {
                    System.out.println("Waiting pending tasks to finish");
                  }
             } catch (InterreptedException e) {
             }
        */
}