public class Implemented implements Runnable {
    @Override
    public void run() {
        while (true)
        System.out.println(Thread.currentThread().getName()+ " Hello");
    }
}
