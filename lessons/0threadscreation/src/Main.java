/*
 * The threads can be created using two ways
 * either extending class Thread or by implementing interface Runnable
 *
 * Runnable vs Thread
 * Use Runnable when you want to separate the task from the thread, allowing the class to extend another class if needed.
 * Extend Thread if you need to override Thread methods or if the task inherently requires direct control over the thread
 * itself, though this limits inheritance.
 *
 * */

public class Main {
    public static void main(String[] args) {
        Extended extended = new Extended();
        Implemented implemented = new Implemented();
        Thread t = new Thread(implemented);
        t.start();
        extended.start();
    }
}