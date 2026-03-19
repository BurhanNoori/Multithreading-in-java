/*
Thread Lifecycle
The lifecycle of a thread in Java consists of several states, which a thread can move through during its execution.

        New: A thread is in this state when it is created but not yet started.
        Runnable: After the start method is called, the thread becomes runnable. It’s ready to run and is waiting for CPU time.
        Running: The thread is in this state when it is executing.
        Blocked/Waiting: A thread is in this state when it is waiting for a resource or for another thread to perform an action.
        Terminated: A thread is in this state when it has finished executing.
*/

public class Main extends Thread {

    public void run () {
        System.out.println("RUNNING"); // RUNNING
        try {
            Thread.currentThread().getName();
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        Main t1 = new Main();
        System.out.println(t1.getState()); // NEW
        t1.start();
        System.out.println(t1.getName());
        System.out.println(t1.getState()); // RUNNABLE
        try {
            System.out.println(Thread.currentThread().getName());
            //Sleeping main thread (slowing down) so that to bring the t1 in timed_waiting state
            Thread.sleep(10);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(t1.getState()); // TIMED_WAITING
        try {
            //The main thread will stop after line no.38 and won't execute the code untill t1 finish its job.
            t1.join();
            // the main thread will print the below line after 20sec i.e. after complete execution of t1.
        System.out.println(t1.getName()+ " " + t1.getState()); // TERMINATED
            System.out.println("say hello");
        } catch (InterruptedException e) {
            throw new RuntimeException();
        }
    }
}