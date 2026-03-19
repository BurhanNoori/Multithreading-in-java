import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.TimeUnit;
/*
What is a ReentrantLock?


It's an advanced locking mechanism in Java that provides synchronized access to resources
"Reentrant" means that the same thread can acquire the lock multiple times without deadlocking
It's an alternative to using the synchronized keyword, offering more features and flexibility


Key Features:

Lock Reentry: Same thread can acquire the lock multiple times
Fairness Option: Can ensure first-come-first-served lock acquisition
Timeout Support: Can attempt to acquire lock with timeout
Lock Polling: Can check if lock is available without blocking
Lock Information: Can query lock status and queue information


                    *                       Methods of ReentrantLock
                                            ========================
1. lock():      Acquires the lock, blocking the current thread until the lock is available. It would block the thread
                until the lock becomes available, potentially leading to situations where a thread waits indefinitely.
                If the lock is already held by another thread, the current thread will wait until it can acquire the lock.
2. tryLock():   Tries to acquire the lock without waiting. Returns true if the lock was acquired, false otherwise.This is
                non-blocking, meaning the thread will not wait if the lock is not available.
3. tryLock(long timeout, TimeUnit unit): Attempts to acquire the lock, but with a timeout. If the lock is not available,
                the thread waits for the specified time before giving up. It is used when you want to attempt to acquire
                the lock without waiting indefinitely. It allows the thread to proceed with other work if the lock isn't
                available within the specified time. This approach is useful to avoid deadlock scenarios and when you
                don't want a thread to block forever waiting for a lock.VReturns true if the lock was acquired within
                the timeout, false otherwise.
4. unlock():    Releases the lock held by the current thread. Must be called in a finally block to ensure that the lock
                is always released even if an exception occurs.
5. lockInterruptibly(): Acquires the lock unless the current thread is interrupted. This is useful when you want to
                        handle interruptions while acquiring a lock.
6. getHoldCount(): Returns number of holds on the lock.

7. isHeldByCurrentThread(): Checks if current thread holds the lock




Difference between intrinsic locks (object locks) and ReentrantLock:
====================================================================

Intrinsic Lock (Object Lock):
* Every Java object has an intrinsic lock (also called monitor lock)
* Used with the synchronized keyword
* Automatically released when synchronized block/method ends
* Cannot be interrupted while waiting
* Less flexible but simpler to use

ReentrantLock:
* It's a separate lock object you explicitly create
* More features and control than intrinsic locks
* Must be explicitly locked and unlocked
* Can be created as fair or unfair
* Supports interruption and timeout

Your understanding is partially correct, but let me clarify:

Both intrinsic locks AND ReentrantLocks are reentrant by nature
This means in both cases, the same thread can acquire the lock multiple times
The main difference is not reentrance (both support it), but rather flexibility and control


Advantages over synchronized:


More flexible timeout options
Ability to interrupt lock acquisition
Fair locking capability
Non-blocking attempts to acquire lock
Better performance in some scenarios


Common Use Cases:


Complex synchronization requirements
Need for timeout capabilities
When fairness is important
When lock information is needed
When interruption of lock acquisition is required


 */
public class RenterantLockEg {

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
                        // Do critical section work
                        System.out.println("Lock acquired");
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
                        System.out.println("Lock acquired with timeout");
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println("Timeout elapsed before acquiring lock");
                }
            }

            public void showLockInfo() {
                System.out.println("Hold count: " + lock.getHoldCount());
                System.out.println("Queue length: " + lock.getQueueLength());
                System.out.println("Is held by current thread: " + lock.isHeldByCurrentThread());
                System.out.println("Is fair: " + lock.isFair());
            }
        }

        // Usage example
        public static void main(String[] args) throws InterruptedException {
            AdvancedFeaturesExample example = new AdvancedFeaturesExample();

            Thread t1 = new Thread();
            Thread t2 = new Thread();
            Thread t3 = new Thread();

            // Demonstrate tryLock
            example.tryLockExample();

            // Demonstrate timeout
            example.tryLockWithTimeout();

            // Show lock information
            example.showLockInfo();

            // Demonstrate reentrant behavior
            ReentrantExample reentrantExample = new ReentrantExample();
            reentrantExample.outerMethod();
        }


}
