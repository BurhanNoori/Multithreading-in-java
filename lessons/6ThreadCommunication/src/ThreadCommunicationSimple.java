import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

public class ThreadCommunicationSimple {

    // ================================
    // 1. Using wait/notify
    // ================================
    static class BufferWN {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity;

        BufferWN(int capacity) { this.capacity = capacity; }

        public synchronized void put(int value) throws InterruptedException {
            while (queue.size() == capacity) {
                wait(); // wait if full
            }
            queue.add(value);
            System.out.println("Produced " + value);
            notifyAll(); // wake up consumer
        }

        public synchronized int take() throws InterruptedException {
            while (queue.isEmpty()) {
                wait(); // wait if empty
            }
            int val = queue.poll();
            System.out.println("Consumed " + val);
            notifyAll(); // wake up producer
            return val;
        }
    }

    static void demoWaitNotify() {
        BufferWN buffer = new BufferWN(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.put(i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException ignored) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.take();
                    Thread.sleep(150);
                }
            } catch (InterruptedException ignored) {}
        });

        producer.start();
        consumer.start();
    }

    // ================================
    // 2. Using ReentrantLock + Condition
    // ================================
    static class BufferLock {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity;
        private final ReentrantLock lock = new ReentrantLock();
        private final Condition notFull = lock.newCondition();
        private final Condition notEmpty = lock.newCondition();

        BufferLock(int capacity) { this.capacity = capacity; }

        public void put(int value) throws InterruptedException {
            lock.lock();
            try {
                while (queue.size() == capacity) {
                    notFull.await();
                }
                queue.add(value);
                System.out.println("Produced " + value);
                notEmpty.signal();
            } finally {
                lock.unlock();
            }
        }

        public int take() throws InterruptedException {
            lock.lock();
            try {
                while (queue.isEmpty()) {
                    notEmpty.await();
                }
                int val = queue.poll();
                System.out.println("Consumed " + val);
                notFull.signal();
                return val;
            } finally {
                lock.unlock();
            }
        }
    }

    static void demoLockCondition() {
        BufferLock buffer = new BufferLock(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.put(i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException ignored) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.take();
                    Thread.sleep(150);
                }
            } catch (InterruptedException ignored) {}
        });

        producer.start();
        consumer.start();
    }

    // ================================
    // 3. Using BlockingQueue
    // ================================
    static void demoBlockingQueue() {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    queue.put(i); // blocks if full
                    System.out.println("Produced " + i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException ignored) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    int val = queue.take(); // blocks if empty
                    System.out.println("Consumed " + val);
                    Thread.sleep(150);
                }
            } catch (InterruptedException ignored) {}
        });

        producer.start();
        consumer.start();
    }

    // ================================
    // Main method to run any demo
    // ================================
    public static void main(String[] args) {
        // Uncomment ONE of the below lines to test:

        // demoWaitNotify();
        // demoLockCondition();
        demoBlockingQueue();
    }

    /*
    *How they differ:

    wait/notify → manual control, classic, but more error-prone.

    ReentrantLock + Condition → cleaner and more powerful (multiple conditions possible).

    BlockingQueue → simplest, recommended in practice.
    * */
}
