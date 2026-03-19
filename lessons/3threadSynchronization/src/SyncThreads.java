//Let’s see an example where two threads are incrementing same couter.

class Counter {
    private int count = 0; // shared resource

    public void increment() {
        count++;
    }

    public synchronized void increment(Boolean sync){
        if(sync) count++;
        //Another way of synchronization if you don't want to make entire method synchronized
        //        synchronized (this) {
        //            count++;
        //        }
    }

    public int getCount() {
        return count;
    }
}

public class SyncThreads extends Thread {
    private Counter counter;

    public SyncThreads(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000000; i++) {
            counter.increment(true);
        }
    }

    public static void main(String[] args) {
        Counter counter = new Counter();
        SyncThreads t1 = new SyncThreads(counter);
        SyncThreads t2 = new SyncThreads(counter);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        }catch (Exception e){

        }
        System.out.println(counter.getCount()); // Expected: 2000, Actual will be random <= 2000
    }
}

/*
    The output of the code is not 2000 because the increment method in the Counter class is not synchronized.
    This results in a race condition when both threads try to increment the count variable concurrently.
    Without synchronization, one thread might read the value of count before the other thread has finished writing its
    incremented value. This can lead to both threads reading the same value, incrementing it, and writing it back,
    effectively losing one of the increments.
    By synchronizing the increment method, you ensure that only one thread can execute this method at a time,
    which prevents the race condition. With this change, the output will consistently be 2000.

 */
