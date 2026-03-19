class Pen {
    public synchronized void writeWithPenAndPaper(Paper paper) {
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + " and trying to use paper " + paper);
        paper.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
    }
}

class Paper {
    public synchronized void writeWithPaperAndPen(Pen pen) {
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + " and trying to use pen " + pen);
        pen.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
    }
}

class Task1 implements Runnable {
    private Pen pen;
    private Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        pen.writeWithPenAndPaper(paper); // thread1 locks pen and tries to lock paper
    }
}

class Task2 implements Runnable {
    private Pen pen;
    private Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        synchronized (pen){
            paper.writeWithPaperAndPen(pen); // thread2 locks paper and tries to lock pen
        }
    }
}


public class DeadLockExample {
    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "Thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();
    }
}

/*
* Assume this is a situation where two player are running for taking hold on two resources
* task1 has hold pen and wants to hold the paper to finish first.
* task2 has hold the paper and wants to hold the pen to finish first.
* Now both has one one resource and waiting to grab other.
* To avoid this situation we put synchronized in task2 run method.
* By this we are calling to grab pen first before holding the paper.
* By doing this, the task2 will not hold paper untill it holds the pen first.
* But the pen was already held by task1 and now the paper is free so it will hold the paper easily.
* synchronized on method is same as :
    ```
    synchronized(this) {
       //method body where this is the class instance for.eg pen or paper.
     }
    ```
* By applying synchronized on method we are allowing one thread per instance to use at a time.
* There are 4 conditions for Deadlocks:
    1. Mutual Exclusion – a resource (pen, paper) can be held by only one thread at a time.
    2. Hold and Wait – a thread holding one resource is waiting for another.
    3. No Preemption – a resource cannot be forcibly taken away; it must be released voluntarily.
    4. Circular Wait – two or more threads form a cycle of waiting.
* */