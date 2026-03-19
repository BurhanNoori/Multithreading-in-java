import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;

public class ReentrantLockDemo {
    // Basic lock example
    static class BasicLockExample {
        private final ReentrantLock lock = new ReentrantLock();
        private int count = 0;

        public void increment() {
            lock.lock();
            try {
                count++;
            } finally {
                lock.unlock();
            }
        }
    }

    // Reentrant behavior example
    static class ReentrantExample {
        private final ReentrantLock lock = new ReentrantLock();

        public void outerMethod() {
            lock.lock();
            try {
                System.out.println("Outer method acquired lock");
                innerMethod(); // Same thread can acquire lock again
            } finally {
                lock.unlock();
            }
        }

        public void innerMethod() {
            lock.lock();
            try {
                System.out.println("Inner method acquired lock");
                // Do something
            } finally {
                lock.unlock();
            }
        }
    }

    // Advanced features example
    static class AdvancedFeaturesExample {
        private final ReentrantLock lock = new ReentrantLock(true); // Fair lock

        public void tryLockExample() {
            boolean acquired = lock.tryLock();
            if (acquired) {
                try {
                    Thread.sleep(1000);
                    // Do critical section work
                    System.out.println("Lock acquired");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println("Could not acquire lock");
            }
        }

        public void tryLockWithTimeout() throws InterruptedException {
            boolean acquired = lock.tryLock(1, TimeUnit.SECONDS);
            if (acquired) {
                try {
                    // Do critical section work
                    Thread.sleep(100);
                    System.out.println("Lock acquired with timeout");
                } finally {
                    lock.unlock();
                }
            } else {
                System.out.println("Timeout elapsed before acquiring lock");
            }
        }

        public void showLockInfo() {
            lock.lock();
            System.out.println("Hold count: " + lock.getHoldCount());
            System.out.println("Queue length: " + lock.getQueueLength());
            System.out.println("Is held by current thread: " + lock.isHeldByCurrentThread());
            System.out.println("Is fair: " + lock.isFair());
            lock.unlock();
        }
    }

    // Usage example
    public static void main(String[] args) throws InterruptedException {
        AdvancedFeaturesExample example = new AdvancedFeaturesExample();

        // Demonstrate tryLock
        example.tryLockExample();

        // Demonstrate timeout
        example.tryLockWithTimeout();

        // Show lock information
        example.showLockInfo();

        Thread t1 = new Thread(()->{
            example.tryLockExample();
            try {
                example.tryLockWithTimeout();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            example.showLockInfo();
        }, "Thread-1");
        Thread t2 = new Thread(()->{
            example.tryLockExample();
            try {
                example.tryLockWithTimeout();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            example.showLockInfo();
        }, "Thread-2");
        Thread t3 = new Thread(()->{
            example.tryLockExample();
            try {
                example.tryLockWithTimeout();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            example.showLockInfo();
        }, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        // Wait for all threads to complete
        try {
            t1.join();
            t2.join();
            t3.join();
            System.out.println("All threads completed");
        } catch (InterruptedException e) {
            System.err.println("Thread joining was interrupted");
            throw e;
        }

        // Demonstrate reentrant behavior
        ReentrantExample reentrantExample = new ReentrantExample();
        reentrantExample.outerMethod();
    }
}