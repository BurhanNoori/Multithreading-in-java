/*
                                                Thread methods
                                                ==============

    1. start( ): Begins the execution of the thread. The Java Virtual Machine (JVM) calls the run() method of the thread.
    2. run( ): The entry point for the thread. When the thread is started, the run() method is invoked.
               If the thread was created using a class that implements Runnable, the run() method will execute the run()
               method of that Runnable object.
    3. sleep(long millis): Causes the currently executing thread to sleep (temporarily cease execution) for the
                           specified number of milliseconds.
    4. join( ): Waits for this thread to die. When one thread calls the join() method of another thread, it pauses the
                execution of the current thread until the thread being joined has completed its execution.
    5. setPriority(int newPriority): Changes the priority of the thread. The priority is a value between Thread.
                                     MIN_PRIORITY (1) and Thread.MAX_PRIORITY (10). But the priority doesn't guarantees
                                     the order of execution. Although it hints the Thread scheduler but OS, no. of cores,
                                     jvm implementation, thread fairness etc are the factors which makes sure that no
                                     thread get starve and get cpu time if available irrespective of its priority.
    6. interrupt(): Interrupts the thread. If the thread is blocked in a call to wait(), sleep(), or join(), it will
                    throw an InterruptedException.
    7. yield(): Thread.yield() is a static method that suggests the current thread temporarily pause its execution to
                allow other threads of the same or higher priority to execute. It’s important to note that yield() is
                just a hint to the thread scheduler, and the actual behavior may vary depending on the JVM and OS
                (same as setPriority).
    8. Thread.setDaemon(boolean): Marks the thread as either a daemon thread or a user thread. When the JVM exits, all
       daemon threads are terminated.

*/

public class MyThread extends Thread {
    //You can assign name using constructor
    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName()+" has started Running...");
        for (int i = 1; i <= 5; i++) {
            System.out.println();
            for (int j = 0; j < 5; j++) {
                //Lets check who completes the loop first
                if(j == 4 ) {
                    System.out.println(Thread.currentThread().getName() + "-   Priority:   " +
                            Thread.currentThread().getPriority() + "-  count:  " + i);
                }
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

        MyThread l = new MyThread("Low Priority Thread      ");
        MyThread m = new MyThread("Medium Priority Thread   ");
        MyThread n = new MyThread("High Priority Thread     ");
        n.setPriority(Thread.MAX_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        l.setPriority(Thread.MIN_PRIORITY);
        l.start();
        m.start();
        n.start();

    }
}

class MyThread2 extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running...");
            //You might expect to see an alternating pattern between Thread-0 and Thread-1 but this is not guaranteed.
            Thread.yield();
        }
    }

    public static void main(String[] args) {
        MyThread2 t1 = new MyThread2();
        MyThread2 t2 = new MyThread2();
        t1.start();
        t2.start();
    }

}

class MyThread3 extends Thread {
    @Override
    public void run() {
        while (true) {
            System.out.println("Hello world! ");
            try {

                Thread.sleep(10000);
            } catch (InterruptedException e) {

            }
        }
    }

    public static void main(String[] args) {
        MyThread3 daemon = new MyThread3();
        daemon.setDaemon(true); // myThread is daemon thread ( like Garbage collector ) now
        MyThread3 t1 = new MyThread3();
        t1.start(); // t1 is user thread
        daemon.start();
        t1.stop();
        System.out.println("Main Done: " + Thread.currentThread().getName());
    }
}

/*

Key points:
Thread priorities are advisory:

Java thread priorities are used to indicate the relative importance of a thread. However, they do not strictly enforce which thread runs first or finishes first.
The thread scheduler is ultimately responsible for determining which thread gets CPU time, and it may not always prioritize high-priority threads before lower-priority ones, especially in a multi-core or multi-threaded environment.
Platform-dependent behavior:

Java thread scheduling is heavily dependent on the underlying operating system. Different operating systems handle thread priorities differently.
Some systems may give higher-priority threads more CPU time, but this is not always guaranteed. On some systems, thread priority might have little to no effect, especially if the system is lightly loaded or the JVM (Java Virtual Machine) implementation does not strongly enforce priorities.
Concurrency and timing:
interrupt
Even though you've assigned different priorities, the actual timing of when threads are scheduled and when they are paused (due to Thread.sleep(10)) can vary due to the JVM's internal thread handling and the OS scheduler.
For example, the high-priority thread might be ready to run, but the OS may decide to run a medium-priority or low-priority thread first, due to the current CPU load, process states, or other factors.
Thread starvation and fairness:

Java's thread scheduler tries to avoid starvation, where low-priority threads are never executed. It ensures fairness by giving some CPU time to all threads, regardless of their priority.
As a result, a lower-priority thread might sometimes get CPU time before or during a higher-priority thread's execution.
 */