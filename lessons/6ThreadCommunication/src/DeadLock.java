public class DeadLock {

    static Thread t1, t2;

    public static void main(String[] args) {
        t1 = new Thread(() -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is working");
                t2.join();
            } catch (InterruptedException e) {
                System.out.printf("interrepted Thread");
            }
        });

        t2 = new Thread( () -> {
            try{
                System.out.println(Thread.currentThread().getName() + " is working");
                t1.join();
            } catch (InterruptedException e) {

            }
        });

        t1.start();
        t2.start();
    }


}
